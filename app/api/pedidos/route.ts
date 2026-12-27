import { connection } from "next/server";

type Pedido = { id: number; mesa: number; platos: string[]; estado: string };

// En memoria: se borra al reiniciar el servidor
const pedidos: Pedido[] = [];

export async function GET() {
  await connection();
  return Response.json(pedidos);
}

export async function POST(request: Request) {
  const { mesa, platos } = await request.json();
  const pedido = { id: pedidos.length + 1, mesa, platos, estado: "pendiente" };
  pedidos.push(pedido);
  return Response.json(pedido, { status: 201 });
}

export async function PATCH(request: Request) {
  const { id, estado } = await request.json();
  const pedido = pedidos.find((p) => p.id === id);
  if (!pedido) return new Response("No existe", { status: 404 });
  pedido.estado = estado;
  return Response.json(pedido);
}