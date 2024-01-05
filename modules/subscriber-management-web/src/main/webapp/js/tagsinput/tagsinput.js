var availableTagsTemp = [];
function Tags(element, subscriberTags, availableTags, inputName) {
	var arrayOfList = subscriberTags;
	var DOMParent = document.querySelector(element);
	var DOMList;
	var DOMInput;
	var input;
	function DOMCreate() {
		var ul = document.createElement('ul');
		var li = document.createElement('li');
		input = document.createElement('input');
		var intersection = availableTags.filter(x => !subscriberTags.includes(x));
		autocomplete(input, intersection, subscriberTags);
		DOMParent.appendChild(ul);
		DOMParent.appendChild(input);
		DOMList = DOMParent.firstElementChild;
		DOMInput = DOMParent.lastElementChild;
	}

	function DOMRender() {
		DOMList.innerHTML = '';
		
		if(arrayOfList[0] == ''){
			arrayOfList = arrayOfList.slice(1);
		}
		
		arrayOfList.forEach(function (currentValue, index) {
			if (!currentValue) {
				return;
			}
			var li = document.createElement('li');
			li.innerHTML = "".concat(currentValue, " <a>&times;</a>");
			li.querySelector('a').addEventListener('click', function () {
				onDelete(index);
				return false;
			});
			DOMList.appendChild(li);

		});
		document.getElementById(inputName).value = arrayOfList.join(",");
	}

	function onKeyUp() {
		DOMInput.addEventListener('keyup', function (event) {
			var text = this.value.trim();
			text = text.replace(/[^\w\s]/gi, '');
			if (text.includes(',') || event.keyCode == 13) {
				if (text.replace(',', '') != '') {
					if (!(arrayOfList.indexOf(text) > -1)) {
						arrayOfList.push(text.replace(',', ''));
					}
					if ((availableTags.indexOf(text) > -1)) {
						availableTags = availableTags.filter(item => item != text).filter(x => !subscriberTags.includes(x));
						autocomplete(input, availableTags, subscriberTags);
					}
				}
				this.value = '';
			}
			DOMRender();
		});
	}

	function onDelete(id) {
		arrayOfList = arrayOfList.filter(function (currentValue, index) {
			if (index == id) {
				return false;
			}
			return currentValue;
		});
		DOMRender();
	}

	function autocomplete(inp, arr, subscriberTags) {
	  /*the autocomplete function takes two arguments,
	  the text field element and an array of possible autocompleted values:*/
		var currentFocus;
		/*execute a function when someone writes in the text field:*/
		inp.addEventListener("input", function (e) {
			autocompletePopulateList(e, this);
		});

		inp.addEventListener("click", function (e) {
			autocompletePopulateList(e, this);
		});

		function autocompletePopulateList(e, ele) {

			var a, b, i, val = ele.value;
			/*close any already open lists of autocompleted values*/
			closeAllLists();
			//if (!val) { return false;} // commented 
			currentFocus = -1;
			/*create a DIV element that will contain the items (values):*/
			a = document.createElement("DIV");
			a.setAttribute("id", ele.id + "autocomplete-list");
			a.setAttribute("class", "autocomplete-items");
			/*append the DIV element as a child of the autocomplete container:*/
			ele.parentNode.appendChild(a);
			/*for each item in the array...*/
			for (i = 0; i < arr.length; i++) {
				/*check if the item starts with the same letters as the text field value:*/
				var indexOf = arr[i].toUpperCase().indexOf(val.toUpperCase());
				if (indexOf > -1 || val == '') {
					/*create a DIV element for each matching element:*/
					b = document.createElement("DIV");
					/*make the matching letters bold:*/
					b.innerHTML = arr[i].substr(0, indexOf);
					b.innerHTML += "<strong>" + arr[i].substr(indexOf, val.length) + "</strong>";
					b.innerHTML += arr[i].substr(indexOf + val.length);
					/*insert a input field that will hold the current array item's value:*/
					b.innerHTML += "<input type='hidden' value='" + arr[i] + "'>";
					/*execute a function when someone clicks on the item value (DIV element):*/
					b.addEventListener("click", function (e) {
						/*insert the value for the autocomplete text field:*/
						inp.value = this.getElementsByTagName("input")[0].value;
						var text = inp.value;
						if (text.replace(',', '') != '') {
							if (!(arrayOfList.indexOf(text) > -1)) {
								arrayOfList.push(text.replace(',', ''));
							}
							if ((availableTags.indexOf(text) > -1)) {
								availableTags = availableTags.filter(item => item != text).filter(x => !subscriberTags.includes(x));
								autocomplete(input, availableTags, subscriberTags);
							}
						}
						DOMRender();
						DOMInput.value = '';
						/*close the list of autocompleted values,
						(or any other open lists of autocompleted values:*/
						closeAllLists();
					});
					a.appendChild(b);
				}
			}
		}


		/*execute a function presses a key on the keyboard:*/
		inp.addEventListener("keydown", function (e) {
			var x = document.getElementById(this.id + "autocomplete-list");
			if (x) x = x.getElementsByTagName("div");
			if (e.keyCode == 40) {
				/*If the arrow DOWN key is pressed,
				increase the currentFocus variable:*/
				currentFocus++;
				/*and and make the current item more visible:*/
				addActive(x);
			} else if (e.keyCode == 38) { //up
				/*If the arrow UP key is pressed,
				decrease the currentFocus variable:*/
				currentFocus--;
				/*and and make the current item more visible:*/
				addActive(x);
			} else if (e.keyCode == 13) {
				/*If the ENTER key is pressed, prevent the form from being submitted,*/
				e.preventDefault();
				if (currentFocus > -1) {
					/*and simulate a click on the "active" item:*/
					if (x) x[currentFocus].click();
				}
			}
		});

		function addActive(x) {
			/*a function to classify an item as "active":*/
			if (!x) return false;
			/*start by removing the "active" class on all items:*/
			removeActive(x);
			if (currentFocus >= x.length) currentFocus = 0;
			if (currentFocus < 0) currentFocus = (x.length - 1);
			/*add class "autocomplete-active":*/
			x[currentFocus].classList.add("autocomplete-active");
		}
		function removeActive(x) {
			/*a function to remove the "active" class from all autocomplete items:*/
			for (var i = 0; i < x.length; i++) {
				x[i].classList.remove("autocomplete-active");
			}
		}
		function closeAllLists(elmnt) {
			/*close all autocomplete lists in the document,
			except the one passed as an argument:*/
			var x = document.getElementsByClassName("autocomplete-items");
			for (var i = 0; i < x.length; i++) {
				if (elmnt != x[i] && elmnt != inp) {
					x[i].parentNode.removeChild(x[i]);
				}
			}
		}
		/*execute a function when someone clicks in the document:*/
		document.addEventListener("click", function (e) {
			closeAllLists(e.target);
		});
	}

	DOMCreate();
	DOMRender();
	onKeyUp();
}