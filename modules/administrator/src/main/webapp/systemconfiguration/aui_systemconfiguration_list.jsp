
<%@ include file="../init.jsp"%>
<script>
console.log('list console');
</script>
<link href="https://cdn.alloyui.com/3.0.1/aui-css/css/bootstrap.min.css" rel="stylesheet"></link>
Paginated List 

<div id="DataTableConsult"></div>
<div id="pagination">
  <ul class="pagination pagination-content">
    <li><a href="#">Prev</a></li>
    <li><a href="#">1</a></li>
    <li><a href="#">2</a></li>
    <li><a href="#">3</a></li>
    <li><a href="#">Next</a></li>
  </ul>
</div>

<script type="text/javascript">
YUI().use('aui-datatable', 'aui-pagination', 'datatable-sort','aui-io-request',	
		function (Y) {  
		           dataPages = [
		        	   {address: '1236 Some Street', city: 'San Francisco', name: 'John A. Smith', state: 'CA'},
		 		      {address: '3271 Another Ave', city: 'New York', name: 'Joan B. Jones', state: 'NY'},
		 		      {address: '9996 Random Road', city: 'Los Angeles', name: 'Bob C. Uncle', state: 'CA'},
		 		      {address: '1623 Some Street', city: 'San Francisco', name: 'John D. Smith', state: 'CA'},
		 		      {address: '9899 Random Road', city: 'Los Angeles', name: 'Bob F. Uncle', state: 'CA'}
		           ];
		           var columns = [
		                { key: 'address', label: 'Address', sortable: true },
		                { key: 'city', label: 'City', sortable: true },
		                { key: 'name', label: 'Name', sortable: true },
		                { key: 'state', label: 'State' }
		           ];

		           var dataTable = new Y.DataTable( {   columns: columns,   data: dataPages,   } ).render('#DataTableConsult');

		          new Y.Pagination({
		                  contentBox: '#pagination .pagination-content',
		                  page: 1,
		                  on: {
		                      changeRequest: function (event) {
		                    	  console.log(' event',event);
		                    	  
		                          var dataPageOne = [
		                        	  {address: 'Some Street1', city: 'San Francisco', name: 'John A. Smith', state: 'CA'},
		        		 		      {address: 'Another Ave1', city: 'New York', name: 'Joan B. Jones', state: 'NY'},
		        		 		      {address: 'Random Road1', city: 'Los Angeles', name: 'Bob C. Uncle', state: 'CA'},
		        		 		      {address: 'Some Street1', city: 'San Francisco', name: 'John D. Smith', state: 'CA'},
		        		 		      {address: 'Random Road1', city: 'Los Angeles', name: 'Bob F. Uncle', state: 'CA'}
		        		 		      ];
		                          var dataPageTwo = [
		                        	  {address: 'Some Street2', city: 'San Francisco', name: 'John A. Smith', state: 'CA'},
		        		 		      {address: 'Another Ave2', city: 'New York', name: 'Joan B. Jones', state: 'NY'},
		        		 		      {address: 'Random Road2', city: 'Los Angeles', name: 'Bob C. Uncle', state: 'CA'},
		        		 		      {address: 'Some Street2', city: 'San Francisco', name: 'John D. Smith', state: 'CA'},
		        		 		      {address: 'Random Road2', city: 'Los Angeles', name: 'Bob F. Uncle', state: 'CA'}
		        		 		      ];
		                          var dataPageThree = [
		                        	  {address: 'Some Street3', city: 'San Francisco', name: 'John A. Smith', state: 'CA'},
		        		 		      {address: 'Another Ave3', city: 'New York', name: 'Joan B. Jones', state: 'NY'},
		        		 		      {address: 'Random Road3', city: 'Los Angeles', name: 'Bob C. Uncle', state: 'CA'},
		        		 		      {address: 'Some Street3', city: 'San Francisco', name: 'John D. Smith', state: 'CA'},
		        		 		      {address: 'Random Road3', city: 'Los Angeles', name: 'Bob F. Uncle', state: 'CA'}];
		                          if (event.state.page === 1) { dataTable.set('data', dataPageOne); }
		                          else if (event.state.page === 2) { dataTable.set('data', dataPageTwo); }
		                          else if (event.state.page === 3) { dataTable.set('data', dataPageThree); }
		                      }
		                  }
		              }).render();
		          }
		        );
</script>


Simple List 
<div id="simpleDataTable"></div>
<script type="text/javascript">
YUI().use(
		  'aui-datatable',
		  function(Y) {
		    var columns = ['name', 'address', 'city', 'state'];

		    var data = [
		      {address: '1236 Some Street', city: 'San Francisco', name: 'John A. Smith', state: 'CA'},
		      {address: '3271 Another Ave', city: 'New York', name: 'Joan B. Jones', state: 'NY'},
		      {address: '9996 Random Road', city: 'Los Angeles', name: 'Bob C. Uncle', state: 'CA'},
		      {address: '1623 Some Street', city: 'San Francisco', name: 'John D. Smith', state: 'CA'},
		      {address: '9899 Random Road', city: 'Los Angeles', name: 'Bob F. Uncle', state: 'CA'}
		    ];

		    new Y.DataTable.Base(
		      {
		        columnset: columns,
		        recordset: data
		      }
		    ).render('#simpleDataTable');
		  }
		);

</script>

AUI List Complex List
<div id="myDataTable"></div>
<script type="text/javascript">

YUI().use(
  'aui-datatable',
  'aui-datatype',
  'datatable-sort',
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

    var nameEditor = new Y.TextAreaCellEditor(
      {
        validator: {
          rules: {
            name: {
              email: true,
              required: true
            }
          }
        }
      }
    );

    var fruitEditor = new Y.DropDownCellEditor(
      {
        editable: true,
        multiple: true,
        options: {
          apple: 'Apple',
          banana: 'Banana',
          cherry: 'Cherry',
          kiwi: 'Kiwi'
        },
        validator: {
          rules: {
            value: {
              required: true
            }
          }
        }
      }
    );

    var nestedCols = [
      {
        editor: nameEditor,
        key: 'name',
        sortable: true
      },
      {
        editor: new Y.TextAreaCellEditor(),
        key: 'address',
        sortable: true
      },
      {
        editor: new Y.TextAreaCellEditor(),
        key: 'city'
      },
      {
        editor: new Y.DropDownCellEditor(
          {
            editable: true,
            options: states
          }
        ),
        key: 'state'
      },
      {
        editor: new Y.TextCellEditor(
          {
            inputFormatter: Y.DataType.String.evaluate,
            validator: {
              rules: {
                value: {
                  number: true,
                  required: true
                }
              }
            }
          }
        ),
        key: 'amount'
      },
      {
        editor: new Y.RadioCellEditor(
          {
            editable: true,
            options: {
              yes: 'Yes',
              no: 'No',
              maybe: 'Maybe'
            }
          }
        ),
        key: 'active'
      },
      {
        editor: new Y.CheckboxCellEditor(
          {
            editable: true,
            multiple: true,
            options: {
              red: 'Red',
              green: 'Green',
              blue: 'Blue'
            }
          }
        ),
        key: 'colors'
      },
      {
        editor: new Y.DateCellEditor(
          {
            calendar: {
              selectionMode: 'multiple',
              showNextMonth: false,
              showPrevMonth: false,
              width: '250px'
            },
            dateFormat: '%m/%d/%Y',
            validator: {
              rules: {
                value: {
                  required: true
                }
              }
            }
          }
        ),
        key: 'last_login'
      },
      {
        editor: fruitEditor,
        key: 'fruit'
      }
    ];

    var dataTable = new Y.DataTable(
      {
        columns: nestedCols,
        data: remoteData,
        editEvent: 'dblclick',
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

    dataTable.get('boundingBox').unselectable();
  }
);
</script>