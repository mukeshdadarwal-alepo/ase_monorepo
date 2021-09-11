<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@ include file="../init.jsp"%>
<script>
	console.log('In form ....1');
</script>
<script>
	console.log('In form ....2');
</script>
<script>
YUI().use(
		  'aui-datatable',
		  'aui-datatype',
		  'datatable-sort',
		  'aui-pagination',
		  function(Y) {
		    var remoteData = [
		      {active: 'yes', address: '1236 Some Street', amount: 5, city: 'San Francisco', colors:['red'], fruit:['banana','cherry'], last_login: '4/19/2007', name: 'John A. Smith', state: 'CA'},
		      {active: 'maybe', address: '9996 Random Road', amount: 0, city: 'Los Angeles', colors:['green'], fruit:['cherry'], last_login:['4/10/2007'], name: 'Bob C. Uncle', state: 'CA'},
		      {active: 'yes', address: '1623 Some Street', amount: 5, city: 'San Francisco', colors:['red'], fruit:['cherry'], last_login: '4/19/2007', name: 'John D. Smith', state: 'CA'},
		      {active: 'no', address: '3217 Another Ave', amount: 3, city: 'New York', colors:['red','blue'], fruit:['apple','cherry'], last_login: '2/15/2006', name: 'Joan E. Jones', state: 'NY'},
		      {active: 'maybe', address: '9899 Random Road', amount: 0, city: 'Los Angeles', colors:['green'], fruit:['banana'], last_login: '1/23/2004', name: 'Bob F. Uncle', state: 'CA'},
		      {active: 'yes', address: '1723 Some Street', amount: 5, city: 'San Francisco', colors:['red'], fruit:['apple'], last_login: '4/19/2007', name: 'John G. Smith', state: 'CA'},
		      {active: 'no', address: '3241 Another Ave', amount: 3, city: 'New York', colors:['red','blue'], fruit:['kiwi'], last_login: '2/15/2006', name: 'Joan H. Jones', state: 'NY'},
		      {active: 'maybe', address: '9909 Random Road', amount: 0, city: 'Los Angeles', colors:['green'], fruit:['apple','banana'], last_login: '1/23/2004', name: 'Bob I. Uncle', state: 'CA'},
		      {active: 'yes', address: '1623 Some Street', amount: 5, city: 'San Francisco', colors:['red'], fruit:['apple','cherry'], last_login: '4/19/2007', name: 'John J. Smith', state: 'CA'},
		      {active: 'no', address: '3721 Another Ave', amount: 3, city: 'New York', colors:['red','blue'], fruit:['banana'], last_login: '2/15/2006', name: 'Joan K. Jones', state: 'NY'}
		    ];

		    var states = ['AL', 'AK', 'AZ', 'AR', 'CA', 'CO', 'CT', 'DE', 'DC', 'FL', 'GA', 'HI', 'ID', 'IL', 'IN', 'IA', 'KS', 'KY', 'LA', 'ME', 'MD', 'MA', 'MI', 'MN', 'MS', 'MO', 'MT', 'NE', 'NV', 'NH', 'NJ', 'NM', 'NY', 'NC', 'ND', 'OH', 'OK', 'OR', 'PA', 'RI', 'SC', 'SD', 'TN', 'TX', 'UT', 'VT', 'VA', 'WA', 'WV', 'WI', 'WY'];

		    var nestedCols = [
		      {
		        key: 'name',
		        sortable: true
		      },
		      {
		        key: 'address',
		        sortable: true
		      },
		      {
		        key: 'city'
		      },
		      {
		        key: 'state'
		      },
		      {
		        key: 'amount'
		      },
		      {
		        key: 'active'
		      },
		      {
		        key: 'colors'
		      },
		      {
		        key: 'last_login'
		      },
		      {
		        key: 'fruit'
		      }
		    ];

		    var dataTable = new Y.DataTable(
		      {
		        columns: nestedCols,
		        data: remoteData,
		        //pagedData: { location: 'footer', pageSizes: [5, 10, 20, 50, 'all'], rowsPerPage: 5, pageLinks: 2 }
		        //editEvent: 'dblclick',
		        plugins: [
		          {
		            cfg: {
		              highlightRange: false
		            },
		            fn: Y.Plugin.DataTableHighlight
		          }
		        ]
		      }
		    ).render('#myDataTable');

		    
		    new Y.Pagination({
		        contentBox: '#pagination .aui-pagination-content',
		        page: 1,
		        on: {
		          changeRequest: function(event) {
		        	 // Y.log('event',event);
		            if (event.state.page === 1) {
		              dataTable.set('data', remoteData.slice(0,5) );
		            } else if (event.state.page === 2) {
		              dataTable.set('data', remoteData.slice(5,10));
		            } else if (event.state.page === 3) {
		              dataTable.set('data', remoteData.slice(10,15));
		            }
		          }
		        }
		      }).render();
		    
		    dataTable.get('boundingBox').unselectable();
		  }
		);
	
</script>
<div id="pagination">
	  <ul class="pagination aui-pagination-content">
	    <li><a href="#">Prev</a>
	    </li>
	    <li><a href="#">1</a>
	    </li>
	    <li><a href="#">2</a>
	    </li>
	    <li><a href="#">3</a>
	    </li>
	    <li><a href="#">Next</a>
	    </li>
	  </ul>
	</div>
	<div id="myDataTable"></div>