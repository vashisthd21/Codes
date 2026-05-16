const addItemBtn = document.getElementById('addItemBtn');
const deleteItemBtn = document.getElementById('deleteItemBtn');
const itemInput = document.getElementById('itemInput');
const itemList = document.getElementById('itemList');
const count = document.getElementById('itemCount');
function updateCount(){
    const totalItems = itemList.children.length;
    count.textContent = 'Total Items: ' + totalItems;
}

addItemBtn.addEventListener('click', function() {
  const itemText = itemInput.value.trim();
  if (itemText === '') {
    alert('Please enter an item.');
    return;
  }

  const li = document.createElement('li');
  li.textContent = itemText;
  itemList.appendChild(li);
  updateCount();
  itemInput.value = '';
});

deleteItemBtn.addEventListener('click', function() {
  const itemText = itemInput.value.trim();
  if (itemText === '') {
    alert('Please enter an item to delete.');
    return;
  }

  const items = itemList.getElementsByTagName('li');
  let itemFound = false;

  for (let i = 0; i < items.length; i++) {
    if (items[i].textContent === itemText) {
      itemList.removeChild(items[i]);
      itemFound = true;
      break;
    }
  }

  if (!itemFound) {
    alert('Item not found in the list.');
  }
  updateCount();
  itemInput.value = '';
});
