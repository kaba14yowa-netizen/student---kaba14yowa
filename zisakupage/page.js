
const button =document.getElementById("addButton");

let id = 3;
let total = 250;
let count = 2;

button.addEventListener("click", function() {

  const productName = document.getElementById("productName").value;
  const price = document.getElementById("price").value;

  if (productName === "" || price === "" || Number(price) <= 0) {
    alert("商品名と価格を入力してください。");
    return;
  }

  const list = document.getElementById("productList");

  const row = document.createElement("tr");
  const idCell = document.createElement("td");
  const nameCell = document.createElement("td");
  const priceCell = document.createElement("td");
  const deleteCell = document.createElement("td");
  const deleteButton = document.createElement("button");

  deleteButton.textContent = "削除";

  idCell.textContent = id;
  nameCell.textContent = productName;
  priceCell.textContent = price + "円";
  
  deleteCell.appendChild(deleteButton);

  row.appendChild(idCell);
  row.appendChild(nameCell);
  row.appendChild(priceCell);
  row.appendChild(deleteCell);
  list.appendChild(row);

  id++;
    total = total + Number(price);
    document.getElementById("total").textContent = total;
    
  count++;
    document.getElementById("count").textContent = count;

    document.getElementById("productName").value = "";
    document.getElementById("price").value = "";

    deleteButton.addEventListener("click", function() {
      row.remove();

      total = total - Number(price);
      count--;

      document.getElementById("total").textContent = total;
      document.getElementById("count").textContent = count;

});

});
