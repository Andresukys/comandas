"use client";

import { useEffect, useState } from "react";

type Pedido = { id: number; mesa: number; platos: string[]; estado: string };

const estados = ["pendiente", "preparando", "listo"];

export default function Cocina() {
  const [pedidos, setPedidos] = useState<Pedido[]>([]);

  async function cargar() {
    const res = await fetch("/api/pedidos");
    if (res.ok) setPedidos(await res.json());
  }

  useEffect(() => {
    const reloj = setInterval(cargar, 3000);
    return () => clearInterval(reloj);
  }, []);

  async function cambiar(id: number, estado: string) {
    await fetch("/api/pedidos", {
      method: "PATCH",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ id, estado }),
    });
    cargar();
  }

  return (
    <main className="flex-1 bg-slate-100 p-6 text-slate-900">
      <div className="mx-auto max-w-3xl space-y-4">
        <h1 className="rounded-xl bg-slate-900 p-5 text-2xl font-bold text-white">
          Comandas · Cocina
        </h1>

        {pedidos.length === 0 && <p>No hay pedidos todavía.</p>}

        {pedidos.map((p) => (
          <section key={p.id} className="rounded-xl bg-white p-5 shadow">
            <h2 className="font-bold">Mesa {p.mesa}</h2>
            <p className="my-2">{p.platos.join(", ")}</p>
            <div className="flex gap-2">
              {estados.map((e) => (
                <button
                  key={e}
                  onClick={() => cambiar(p.id, e)}
                  className={`rounded-lg px-3 py-2 font-medium ${
                    p.estado === e ? "bg-orange-500 text-white" : "bg-slate-200"
                  }`}
                >
                  {e}
                </button>
              ))}
            </div>
          </section>
        ))}
      </div>
    </main>
  );
}