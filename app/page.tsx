"use client";

import { useState } from "react";

const carta = ["Hamburguesa", "Patatas", "Ensalada", "Agua", "Refresco"];

export default function Sala() {
  const [mesa, setMesa] = useState(1);
  const [platos, setPlatos] = useState<string[]>([]);
  const [enviados, setEnviados] = useState<string[]>([]);

  async function enviar() {
    const res = await fetch("/api/pedidos", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ mesa, platos }),
    });
    if (!res.ok) return alert("No se pudo enviar el pedido");
    setEnviados([...enviados, `Mesa ${mesa}: ${platos.join(", ")}`]);
    setPlatos([]);
  }

  return (
    <main className="flex-1 bg-slate-100 p-6 text-slate-900">
      <div className="mx-auto max-w-3xl space-y-4">
        <h1 className="rounded-xl bg-slate-900 p-5 text-2xl font-bold text-white">
          Comandas · Sala
        </h1>

        <section className="rounded-xl bg-white p-5 shadow">
          <h2 className="mb-2 font-bold">Mesa</h2>
          <div className="flex gap-2">
            {[1, 2, 3, 4, 5].map((n) => (
              <button
                key={n}
                onClick={() => setMesa(n)}
                className={`h-12 w-12 rounded-lg font-bold ${
                  mesa === n ? "bg-orange-500 text-white" : "bg-slate-200"
                }`}
              >
                {n}
              </button>
            ))}
          </div>
        </section>

        <section className="rounded-xl bg-white p-5 shadow">
          <h2 className="mb-2 font-bold">Carta</h2>
          <div className="grid grid-cols-2 gap-3 sm:grid-cols-3">
            {carta.map((plato) => (
              <button
                key={plato}
                onClick={() => setPlatos([...platos, plato])}
                className="rounded-lg border border-slate-200 p-4 font-medium hover:border-orange-500 hover:bg-orange-50"
              >
                {plato}
              </button>
            ))}
          </div>
        </section>

        <section className="rounded-xl bg-white p-5 shadow">
          <h2 className="font-bold">Pedido de la mesa {mesa}</h2>
          <p className="my-2">{platos.join(", ") || "Todavía no hay platos"}</p>
          <button
            onClick={enviar}
            disabled={platos.length === 0}
            className="w-full rounded-lg bg-orange-500 p-3 font-bold text-white disabled:opacity-40"
          >
            Enviar a cocina
          </button>
        </section>

        <section className="rounded-xl bg-white p-5 shadow">
          <h2 className="font-bold">Enviados</h2>
          <ul>
            {enviados.map((pedido, i) => (
              <li key={i} className="border-b border-slate-100 py-2">{pedido}</li>
            ))}
          </ul>
        </section>
      </div>
    </main>
  );
}