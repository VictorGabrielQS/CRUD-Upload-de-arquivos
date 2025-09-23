const API = "http://localhost:8080/produtos";

// Cadastrar produto com imagem
document.getElementById("formProduto").addEventListener("submit", async (e) => {
  e.preventDefault();

  const formData = new FormData(e.target); // Envia como multipart

  await fetch(API, {
    method: "POST",
    body: formData
  });

  e.target.reset();
  listarProdutos();
});

// Listar produtos
async function listarProdutos() {
  const res = await fetch(API);
  const produtos = await res.json();

  const lista = document.getElementById("listaProdutos");
  lista.innerHTML = "";

  produtos.forEach(p => {
    const li = document.createElement("li");

    // Exibir imagem (se existir)
    let imgTag = "";
    if (p.imagem) {
      imgTag = `<img src="data:image/jpeg;base64,${p.imagem}" width="350" />`;
    }

    li.innerHTML = `${imgTag} ${p.nome} - R$ ${p.preco} - Qtd: ${p.quantidade}`;
    lista.appendChild(li);
  });
}

listarProdutos();
