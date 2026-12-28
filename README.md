# Comandas

Aplicación web para enviar pedidos desde la sala de un restaurante a la cocina. Es un proyecto personal de aprendizaje, con datos inventados.

## Funciones

- **Sala:** elegir mesa, añadir platos y enviar el pedido.
- **Cocina:** ver los pedidos (se actualiza cada 3 segundos) y marcarlos como pendiente, preparando o listo.
- **API REST** en Java: `GET`, `POST` y `PATCH` en `/api/pedidos`.

## Capturas

### Sala
![Pantalla de sala](docs/sala.png)

### Cocina
![Pantalla de cocina](docs/cocina.png)

## Tecnologías

- **Web:** Next.js, React, TypeScript y Tailwind CSS
- **Servidor:** Java 21, Spring Boot y Spring Data JPA
- **Base de datos:** PostgreSQL

## Cómo ejecutarlo

### Con Docker

Solo necesitas Docker:

```bash
docker compose up --build
```

Abre http://localhost:3000 (sala) y http://localhost:3000/cocina.

### Sin Docker

Necesitas Node.js, un JDK 21 o superior y PostgreSQL con una base de datos llamada `comandas`. El servidor lee la contraseña del usuario `postgres` de la variable de entorno `DB_PASSWORD` (en PowerShell: `$env:DB_PASSWORD="tu_contraseña"`).

```bash
git clone https://github.com/Andresukys/comandas.git
cd comandas
```

**Servidor** (puerto 8080), en una terminal:

```bash
cd backend
./mvnw spring-boot:run      # En Windows: .\mvnw.cmd spring-boot:run
```

**Web**, en otra terminal desde la carpeta `comandas`:

```bash
npm install
npm run dev
```

- Sala: http://localhost:3000
- Cocina: http://localhost:3000/cocina

## Limitaciones y próximos pasos

- Validar los datos que recibe la API.
- Añadir pruebas y publicar una demo.

## Autor

Juan Andrés Ruiz · [GitHub](https://github.com/Andresukys)
