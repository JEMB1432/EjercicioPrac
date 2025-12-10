    const btnsave = document.getElementById('btnAddForm');
    btnsave.addEventListener('click', saveData);

    const btnSearch = document.getElementById('btnSearch');
    btnSearch.addEventListener('click', getById);

    const inputName = document.getElementById('name');
    inputName.addEventListener("input", validateName); 

    const inputEmail = document.getElementById('email');
    inputEmail.addEventListener("input", validateEmail);

    const btnUpdate = document.getElementById('btnUpdateForm');
    btnUpdate.addEventListener('click', updateUser);

    const resultSerch = document.getElementById('result-search');
    const searchInput = document.getElementById('search-input');

    const formUpdate = document.getElementById('updateUserSection');
    const formAdd = document.getElementById('addUserSection');


    function validateName() {
        let name = inputName.value;
        if (name.length < 3) {
            inputName.classList.add("error-input");
            inputName.classList.remove("success-input");
        }else {
            inputName.classList.add("success-input");
            inputName.classList.remove("error-input");
        }
    }

    function validateEmail() {
        let email = inputEmail.value;

        if (email.length < 7) {
            inputEmail.classList.add("error-input");
            inputEmail.classList.remove("success-input");
        }else {
            inputEmail.classList.add("success-input");
            inputEmail.classList.remove("error-input");
        }
    }

    function validateAll() {
        let name = inputName.value;
        let email = inputEmail.value;
        if (name.length < 3 || email.length < 5) {
            return false;
        }
        return true;
    }


function saveData(event) {
        event.preventDefault();
        if (!validateAll()) {
            inputName.classList.add("error-input");
            inputEmail.classList.add("error-input");
            showToast("Por favor, complete todos los campos.", 'error');
            return;
        } else {
            fetch("/user", {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify({
                    name: inputName.value,
                    email: inputEmail.value
                })
            }).then(response => {
                if (response.ok) {
                    getAllUsers();
                    showToast("Usuario guardado exitosamente.");
                } else {
                    showToast("Error al guardar el usuario.", 'error');
                }
                return response.json();
            }).then(data => {
                console.log(data);
            })
            .catch(error => {
                showToast("Error al guardar el usuario.", 'error');
            });
        }
    }

function getAllUsers() {
        let usersContainer = document.getElementById('usersContainer');

        fetch("/user")
        .then(response => response.json())
        .then(data => {
            let userList = data.users;
            if( !userList || userList.length === 0) {
                usersContainer.innerHTML = '<p>No hay contactos disponibles.</p>';
                return;
            }

            usersContainer.innerHTML = '';
            userList.forEach(user => {
                usersContainer.innerHTML += `
                    <div class="card">
                    <div class="title-card">
                        <h3>${user.name}</h3>
                        <p class="id-card">${user.id}</p>
                    </div>
                    <hr>
                    <div class="phone-section">
                        <img src="icons/email.svg" alt="Telefono">
                        <p> ${user.email}</p>
                    </div>
                    <div class="buttons-container">
                        <button class="button-card" id="update" onclick="editUser(${user.id})">
                            <img src="icons/edit.svg" alt="Editar">
                        </button>
                        <button class="button-card" id="delete" onclick="deleteUser(${user.id})">
                            <img src="icons/delete.svg" alt="eliminar">
                        </button>
                    </div>
                    </div>
                `
            });
        })
        .catch(error => {
            console.error("Error fetching contacts:", error);
        });
    }


    function getById(event) {}

    function deleteUser(id) {}

    function updateUser(event) {
        event.preventDefault();
        const id = document.getElementById('idUpdate').value;
        const name = document.getElementById('nameUpdate').value;
        const email = document.getElementById('emailUpdate').value;
        fetch(`/user/${id}`, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                name: name,
                email: email
            })
        }).then(response => {
            if (response.ok) {
                getAllUsers();
                showToast("Usuario actualizado exitosamente.");
                formAdd.classList.remove('disabled');
                formUpdate.classList.add('disabled');
            } else {
                showToast("Error al actualizar el usuario.", 'error');
            }
            return response.json();
        }).then(data => {
            console.log(data);
        })
        .catch(error => {
            showToast("Error al actualizar el usuario.", 'error');
        });
    }

    function editUser(id) {
        fetch(`/user/${id}`)
        .then(response => {
            console.log(response);
            return response.json();
        })
        .then(data => {
            console.log(data);
            const user = data.user;
            document.getElementById('nameUpdate').value = user.name;
            document.getElementById('emailUpdate').value = user.email;
            document.getElementById('idUpdate').value = user.id;
            document.getElementById('updateUserSection').classList.remove('disabled');
            formUpdate.classList.remove('disabled');
            formAdd.classList.add('disabled');
        }).catch(error => {
            showToast("Error al obtener los datos del usuario.", 'error');
        });
    }

    function showToast(message, type = 'success') {
        const toast = document.getElementById('toast');
        if (!toast) { return; }

        toast.textContent = message;
        toast.className = `toast ${type} show`;

        setTimeout(() => {
            toast.classList.remove('show');
        }, 3000);
    }

    getAllUsers();