<style>
  #ai-sidebar-container {
    position: fixed;
    top: 0;
    right: 0;
    height: 100vh;
    width: 20vw;
    min-width: 300px;
    transform: translateX(100%);
    transition: transform 0.3s ease;
    z-index: 99999;
    background: white;
    box-shadow: -2px 0 10px rgba(0,0,0,0.1);
  }

  #ai-sidebar-container.dragging {
    transition: none;
  }

  #ai-sidebar-container.expanded {
    transform: translateX(0);
  }

  #sidebar-toggle {
    position: fixed;
    right: 0;
    top: 50%;
    transform: translateY(-50%);
    width: 25px;
    height: 50px;
    background: #007bff;
    display: flex;
    align-items: center;
    justify-content: center;
    cursor: pointer;
    border-radius: 6px 0 0 6px;
    box-shadow: -2px 0 5px rgba(0,0,0,0.2);
    transition: right 0.3s ease;
    z-index: 100001;
    user-select: none;
  }

  #sidebar-toggle.dragging {
    transition: none;
  }

  body:has(#ai-sidebar-container.expanded) #sidebar-toggle {
    transform: translateY(-50%) translateX(calc(-1 * var(--sidebar-width, 20vw)));
  }

  #sidebar-toggle:hover {
    background: #0056b3;
  }

  #drag-handle {
    position: absolute;
    left: 0;
    top: 0;
    width: 4px;
    height: 100%;
    cursor: ew-resize;
    background: transparent;
    z-index: 100002;
  }

  #drag-handle:hover {
    background: rgba(0, 123, 255, 0.4);
    width: 6px;
  }

  #toggle-arrow {
    color: white;
    font-size: 20px;
    font-weight: bold;
  }

  #sidebar-content {
    width: 100%;
    height: 100%;
    background: white;
    overflow: hidden;
    position: relative;
  }

  #sidebar-content #sidebar-div-wrapper {
    width: 100% !important;
    height: 100% !important;
    position: relative !important;
    right: 0 !important;
  }

  #sidebar-content iframe {
    width: 100% !important;
    height: 100% !important;
    border: none !important;
    pointer-events: auto;
  }

  #sidebar-content.dragging iframe {
    pointer-events: none;
  }

  #content {
    transition: margin-right 0.3s ease;
    margin-right: 0 !important;
  }

  body:has(#ai-sidebar-container.expanded) #content {
    margin-right: var(--sidebar-width, 20vw) !important;
  }

  body {
    margin: 0 !important;
    padding: 0 !important;
    overflow-x: hidden;
  }

  @media (max-width: 768px) {
    #ai-sidebar-container {
      width: 100%;
      min-width: unset;
      right: -100%;
    }
    
    #ai-sidebar-container.expanded {
      right: 0;
    }
    
    #sidebar-toggle {
      width: 35px;
      height: 60px;
    }
    
    #ai-sidebar-container.expanded ~ #sidebar-toggle {
      right: calc(100% - 35px);
    }

    #drag-handle {
      display: none;
    }

    body:has(#ai-sidebar-container.expanded) #content {
      margin-right: 0 !important;
    }
  }
</style>
<div id="sidebar-toggle">
  <span id="toggle-arrow">&lt;</span>
</div>

<div id="ai-sidebar-container">
  <div id="drag-handle"></div>
  <div id="sidebar-content"></div>
</div>

<script>
  (function() {
    // If a previous version of this script is running, clean it up first.
    if (window.destroyAgentAssist) {
      window.destroyAgentAssist();
    }

    const config = {
      minWidthPx: 300,
      maxWidthVw: 0.9,
      contentTimeoutMs: 5000,
      contentPollIntervalMs: 250,
      initialWidthVw: 0.3
    };
    
    /**
     * Initializes the Agent Assist sidebar, including its toggle and drag functionalities.
     * This function is designed to run once the DOM is ready and can be re-triggered by Liferay's navigation events.
     */
    function initializeAiSidebar() {
      var container = document.getElementById('ai-sidebar-container');
      if (!container || container.dataset.agentAssistInitialized === 'true') {
        return; // Already initialized or container not found
      }
      container.dataset.agentAssistInitialized = 'true';

      var toggleBtn = document.getElementById('sidebar-toggle'),
          arrow = document.getElementById('toggle-arrow'),
          dragHandle = document.getElementById('drag-handle'),
          content = document.getElementById('sidebar-content'),
          main = document.querySelector('#content');

      if (!toggleBtn || !arrow || !dragHandle || !content || !main) {
        console.error('Agent Assist: One or more required sidebar elements are missing from the DOM.');
        return;
      }

      var dragging = false,
          startX = 0,
          rafPending = false;
      
      window.aiSidebarWidgetLoaded = window.aiSidebarWidgetLoaded || false;

      window.chatArgsFrame = {
        slug: "${ai_assistant_slug!''}",
        domain: "${ai_assistant_domain!''}",
        getUserData: function() {
          return {
            authToken: "${authToken!''}",
            companyDomain: "${company_domain!''}",
            port: "${server_port!''}",
            timestamp: new Date().toISOString(),
            page_url: window.location.href
          };
        }
      };

      /**
       * Handles messages from the iframe, specifically for requesting user data.
       * @param {MessageEvent} event - The message event from the iframe.
       */
      function handleIframeMessage(event) {
        if (event.origin !== window.chatArgsFrame.domain) return;
        if (event.data && event.data.type === 'USER_DATA_REQUEST') {
          var userData = {};
          try {
            if (window.chatArgsFrame && typeof window.chatArgsFrame.getUserData === 'function') {
              userData = window.chatArgsFrame.getUserData();
            }
          } catch (error) {
            console.error("Error calling getUserData:", error);
          }
          event.source.postMessage({
            type: 'USER_DATA_RESPONSE',
            messageId: event.data.messageId,
            userData: userData
          }, event.origin);
        }
      }

      /**
       * Sets the width of the sidebar and adjusts the margin of the main content area.
       * @param {number} px - The target width in pixels.
       */
      function setWidth(px) {
        var w = Math.max(config.minWidthPx, Math.min(window.innerWidth * config.maxWidthVw, px));
        document.documentElement.style.setProperty('--sidebar-width', w + 'px');
        container.style.width = w + 'px';
        if (container.classList.contains('expanded')) {
          main.style.marginRight = w + 'px';
        }
      }

      /**
       * Waits for the chat widget's wrapper to be available in the DOM and moves it into the sidebar.
       * This is necessary because the external script creates the widget at the top level of the document.
       * It will poll for a few seconds before timing out.
       */
      function ensureContentIsPresent() {
        var startTime = Date.now();

        function check() {
          var widgetWrapper = document.getElementById('sidebar-div-wrapper');
          if (widgetWrapper && content) {
            content.appendChild(widgetWrapper);
            widgetWrapper.style.cssText = 'position:relative;right:0;width:100%;height:100%;display:block';
          } else if (Date.now() - startTime < config.contentTimeoutMs) {
            setTimeout(check, config.contentPollIntervalMs);
          } else {
            console.error('Agent Assist: Timed out waiting for chat widget content to appear.');
            content.innerHTML = '<div style="padding: 20px; text-align: center; color: #721c24; background-color: #f8d7da; border: 1px solid #f5c6cb; border-radius: .25rem;">Could not load Agent Assist content. Please try again.</div>';
          }
        }
        check();
      }

      /**
       * Loads the external chat widget script and initializes the iframe with necessary parameters.
       * It ensures that the widget is not loaded multiple times and handles potential script loading failures.
       * It also resets its state after SPA navigations if the widget's DOM has been removed.
       */
      function loadChatWidget() {
        // After SPA navigation, the widget's DOM might be gone but the flag still true.
        // We check for the widget's main container. If it's missing, we reset the flag to force reload.
        var widgetWrapper = document.getElementById('sidebar-div-wrapper');
        if (window.aiSidebarWidgetLoaded && (!widgetWrapper || !document.body.contains(widgetWrapper))) {
          window.aiSidebarWidgetLoaded = false;
        }
        
        if (window.aiSidebarWidgetLoaded) {
          return; // Already loaded and present
        }

        window.aiSidebarWidgetLoaded = true;
        try {
          var s = document.createElement('script');
          s.setAttribute('src', window.chatArgsFrame.domain + '/widget/frame.js');
          s.setAttribute('crossorigin', 'anonymous');
          
          s.onload = function() {
            ensureContentIsPresent();
            var iframe = document.querySelector('iframe[src^="' + window.chatArgsFrame.domain + '"]');
            if (iframe) {
              iframe.allow = "clipboard-write; microphone " + window.chatArgsFrame.domain;
              var currentSrc = iframe.src;
              var timestamp = new Date().getTime();
              iframe.src = currentSrc + (currentSrc.indexOf('?') > -1 ? '&t=' : '?t=') + timestamp;
            } else {
              console.warn('Agent Assist: Chat widget script loaded, but the iframe was not found.');
            }
          };

          s.onerror = function() {
            console.error('Agent Assist: Failed to load chat widget script from ' + s.src);
            window.aiSidebarWidgetLoaded = false;
            content.innerHTML = '<div style="padding: 20px; text-align: center; color: #721c24; background-color: #f8d7da; border: 1px solid #f5c6cb; border-radius: .25rem;">Failed to load Agent Assist. Please check your connection and try again.</div>';
          };

          document.body.appendChild(s);

        } catch (err) {
          console.error("Agent Assist: A critical error occurred during initialization.", err);
          window.aiSidebarWidgetLoaded = false;
          content.innerHTML = '<div style="padding: 20px; text-align: center; color: #721c24; background-color: #f8d7da; border: 1px solid #f5c6cb; border-radius: .25rem;">An unexpected error occurred.</div>';
        }
      }

      /**
       * Toggles the sidebar's visibility.
       */
      function toggleSidebar() {
        var isExpanded = container.classList.toggle('expanded');
        
        if (isExpanded) {
          arrow.innerHTML = '&gt;';
          setWidth(window.innerWidth * config.initialWidthVw);
          loadChatWidget();
        } else {
          arrow.innerHTML = '&lt;';
          main.style.marginRight = '0';
        }
      }

      /**
       * Initiates the drag-to-resize functionality for the sidebar.
       * @param {MouseEvent|TouchEvent} e - The mouse or touch event.
       */
      function startDrag(e) {
        if (!container.classList.contains('expanded')) return;
        dragging = true;
        startX = e.clientX || e.touches[0].clientX;
        container.classList.add('dragging');
        toggleBtn.classList.add('dragging');
        content.classList.add('dragging');
        main.style.transition = 'none';
        document.body.style.cssText += 'cursor:ew-resize;user-select:none';
        e.preventDefault();
      }
      
      /**
       * The actual resize logic, throttled by requestAnimationFrame for performance.
       */
      function performDrag() {
        setWidth(container.offsetWidth + (startX - (this.clientX || this.touches[0].clientX)));
        startX = this.clientX || this.touches[0].clientX;
        rafPending = false;
      }

      /**
       * Handles the dragging movement to resize the sidebar.
       * @param {MouseEvent|TouchEvent} e - The mouse or touch event.
       */
      function doDrag(e) {
        if (!dragging || rafPending) return;
        rafPending = true;
        requestAnimationFrame(performDrag.bind(e));
      }

      /**
       * Concludes the drag-to-resize operation.
       */
      function stopDrag() {
        if (!dragging) return;
        dragging = false;
        container.classList.remove('dragging');
        toggleBtn.classList.remove('dragging');
        content.classList.remove('dragging');
        main.style.transition = 'margin-right 0.3s ease';
        document.body.style.cssText = document.body.style.cssText.replace(/cursor:[^;]+;?/g,'').replace(/user-select:[^;]+;?/g,'');
      }

      function handleResize() {
        if (container.classList.contains('expanded')) {
          setWidth(container.offsetWidth);
        }
      }

      // --- Event Listeners ---
      toggleBtn.addEventListener('click', toggleSidebar);
      dragHandle.addEventListener('mousedown', startDrag);
      dragHandle.addEventListener('touchstart', startDrag, { passive: false });

      document.addEventListener('mousemove', doDrag);
      document.addEventListener('touchmove', doDrag, { passive: false });
      document.addEventListener('mouseup', stopDrag);
      document.addEventListener('touchend', stopDrag);
      
      window.addEventListener('resize', handleResize);
      window.addEventListener('message', handleIframeMessage);

      // Cleanup function to remove listeners and prevent memory leaks.
      window.destroyAgentAssist = function() {
        toggleBtn.removeEventListener('click', toggleSidebar);
        dragHandle.removeEventListener('mousedown', startDrag);
        dragHandle.removeEventListener('touchstart', startDrag);
        document.removeEventListener('mousemove', doDrag);
        document.removeEventListener('touchmove', doDrag);
        document.removeEventListener('mouseup', stopDrag);
        document.removeEventListener('touchend', stopDrag);
        window.removeEventListener('resize', handleResize);
        window.removeEventListener('message', handleIframeMessage);
        if (container) container.dataset.agentAssistInitialized = 'false';
      }
    }

    // --- Initialization ---
    // Handles both standard page loads and Liferay's single-page application navigation.
    if (typeof Liferay !== 'undefined') {
      Liferay.on('endNavigate', initializeAiSidebar);
    }

    if (document.readyState === 'loading') {
      document.addEventListener('DOMContentLoaded', initializeAiSidebar);
    } else {
      // DOM is already ready
      initializeAiSidebar();
    }
  })();
</script>
