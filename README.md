# Comandas

Aplicación web para enviar pedidos desde la sala de un restaurante a la cocina. Es un proyecto personal de aprendizaje, con datos inventados.

## Funciones

- **Sala:** elegir mesa, añadir platos y enviar el pedido.
- **Cocina:** ver los pedidos (se actualiza cada 3 segundos) y marcarlos como pendiente, preparando o listo.
- **API:** `GET`, `POST` y `PATCH` en `/api/pedidos`.

## Capturas

### Sala
![Pantalla de sala](docs/sala.png)

### Cocina
![Pantalla de cocina](docs/cocina.png)

## Tecnologías

Next.js · React · TypeScript · Tailwind CSS

## Cómo ejecutarlo

Necesitas Node.js instalado.

```bash
git clone https://github.com/Andresukys/comandas.git
cd comandas
npm install
npm run dev
```

- Sala: http://localhost:3000
- Cocina: http://localhost:3000/cocina

## Limitaciones y próximos pasos

- Los pedidos se guardan en memoria y se borran al reiniciar el servidor.
- Guardarlos en PostgreSQL.
- Validar los datos que recibe la API.
- Publicar una demo.

## Autor

Juan Andrés Ruiz · [GitHub](https://github.com/Andresukys)
