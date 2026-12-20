import { useState } from 'react';
import { Package, ShoppingCart, ShieldCheck, AlertTriangle, Truck } from 'lucide-react';

type Role = 'ADMIN' | 'VENDOR' | 'RESTAURANT';

interface ProductItem {
  id: string;
  name: string;
  category: 'DAIRY' | 'GROCERY' | 'PACKAGING';
  pricePerUnit: number;
  unit: string;
  stock: number;
  expiryDate: string;
}

interface OrderItem {
  invoiceNumber: string;
  productName: string;
  quantity: number;
  totalAmount: number;
  status: 'PENDING' | 'APPROVED' | 'DISPATCHED' | 'DELIVERED';
}

const initialProducts: ProductItem[] = [
  { id: 'P-101', name: 'Fresh Malai Paneer', category: 'DAIRY', pricePerUnit: 320, unit: 'kg', stock: 8, expiryDate: '2026-12-23' },
  { id: 'P-102', name: 'Basmati Rice (Wholesale)', category: 'GROCERY', pricePerUnit: 95, unit: 'kg', stock: 120, expiryDate: '2027-06-15' },
  { id: 'P-103', name: 'Takeaway Box 500ml', category: 'PACKAGING', pricePerUnit: 6, unit: 'piece', stock: 500, expiryDate: '2028-01-01' },
];

const initialOrders: OrderItem[] = [
  { invoiceNumber: 'INV-A1B2C3D4', productName: 'Fresh Malai Paneer', quantity: 10, totalAmount: 3200, status: 'APPROVED' },
  { invoiceNumber: 'INV-E5F6G7H8', productName: 'Takeaway Box 500ml', quantity: 200, totalAmount: 1200, status: 'DISPATCHED' },
];

export default function App() {
  const [role, setRole] = useState<Role>('RESTAURANT');
  const [products] = useState<ProductItem[]>(initialProducts);
  const [orders] = useState<OrderItem[]>(initialOrders);

  return (
    <div className="min-h-screen bg-slate-50">
      {/* Top Navbar */}
      <header className="bg-emerald-700 text-white shadow">
        <div className="max-w-6xl mx-auto px-6 py-4 flex items-center justify-between">
          <div>
            <h1 className="text-xl font-bold tracking-tight">B2B FoodTech ERP</h1>
            <p className="text-emerald-100 text-xs">Cloud Restaurant Supply & Kitchen Inventory Platform</p>
          </div>
          <div className="flex gap-2">
            {(['ADMIN', 'VENDOR', 'RESTAURANT'] as Role[]).map((r) => (
              <button
                key={r}
                onClick={() => setRole(r)}
                className={`px-3 py-1.5 rounded-md text-xs font-semibold transition ${
                  role === r ? 'bg-white text-emerald-800' : 'bg-emerald-600 text-white hover:bg-emerald-500'
                }`}
              >
                {r}
              </button>
            ))}
          </div>
        </div>
      </header>

      {/* Main Content */}
      <main className="max-w-6xl mx-auto px-6 py-8 space-y-6">
        {/* Role Banner */}
        <div className="bg-white border border-slate-200 rounded-xl p-5 flex items-center justify-between shadow-sm">
          <div>
            <h2 className="text-lg font-semibold text-slate-800">{role} Dashboard</h2>
            <p className="text-sm text-slate-500">
              {role === 'ADMIN' && 'Monitor organizations, system health, and platform-wide supply flow.'}
              {role === 'VENDOR' && 'Manage wholesale catalog, batch expiry dates, and low-stock alerts.'}
              {role === 'RESTAURANT' && 'Order bulk supplies, track deliveries, and view auto-generated invoices.'}
            </p>
          </div>
          <div className="flex items-center gap-2 text-emerald-700 bg-emerald-50 px-3 py-1.5 rounded-lg text-sm font-medium">
            {role === 'ADMIN' && <ShieldCheck className="w-4 h-4" />}
            {role === 'VENDOR' && <Package className="w-4 h-4" />}
            {role === 'RESTAURANT' && <ShoppingCart className="w-4 h-4" />}
            <span>Active View</span>
          </div>
        </div>

        {/* Summary Cards */}
        <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
          <div className="bg-white p-5 rounded-xl border border-slate-200 shadow-sm">
            <p className="text-xs text-slate-500 uppercase font-semibold">Catalog Items</p>
            <p className="text-2xl font-bold text-slate-800 mt-1">{products.length}</p>
          </div>
          <div className="bg-white p-5 rounded-xl border border-amber-200 bg-amber-50/40 shadow-sm">
            <p className="text-xs text-amber-700 uppercase font-semibold flex items-center gap-1">
              <AlertTriangle className="w-3.5 h-3.5" /> Low-Stock Alerts
            </p>
            <p className="text-2xl font-bold text-amber-800 mt-1">
              {products.filter((p) => p.stock <= 10).length}
            </p>
          </div>
          <div className="bg-white p-5 rounded-xl border border-slate-200 shadow-sm">
            <p className="text-xs text-slate-500 uppercase font-semibold flex items-center gap-1">
              <Truck className="w-3.5 h-3.5" /> Active Orders
            </p>
            <p className="text-2xl font-bold text-slate-800 mt-1">{orders.length}</p>
          </div>
        </div>

        {/* Wholesale Catalog Table */}
        <section className="bg-white rounded-xl border border-slate-200 shadow-sm overflow-hidden">
          <div className="px-5 py-4 border-b border-slate-200 font-semibold text-slate-800">
            Wholesale Ingredient & Packaging Catalog
          </div>
          <table className="w-full text-sm text-left">
            <thead className="bg-slate-50 text-slate-600">
              <tr>
                <th className="px-5 py-3">Item</th>
                <th className="px-5 py-3">Category</th>
                <th className="px-5 py-3">Price</th>
                <th className="px-5 py-3">Stock</th>
                <th className="px-5 py-3">Expiry</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-100">
              {products.map((p) => (
                <tr key={p.id}>
                  <td className="px-5 py-3 font-medium text-slate-800">{p.name}</td>
                  <td className="px-5 py-3">
                    <span className="px-2 py-0.5 rounded bg-slate-100 text-slate-700 text-xs">{p.category}</span>
                  </td>
                  <td className="px-5 py-3">₹{p.pricePerUnit} / {p.unit}</td>
                  <td className="px-5 py-3">
                    <span className={p.stock <= 10 ? 'text-amber-700 font-semibold' : 'text-slate-700'}>
                      {p.stock} {p.unit}
                    </span>
                  </td>
                  <td className="px-5 py-3 text-slate-500">{p.expiryDate}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </section>

        {/* Recent Bulk Orders Table */}
        <section className="bg-white rounded-xl border border-slate-200 shadow-sm overflow-hidden">
          <div className="px-5 py-4 border-b border-slate-200 font-semibold text-slate-800">
            Recent Bulk Orders & Invoices
          </div>
          <table className="w-full text-sm text-left">
            <thead className="bg-slate-50 text-slate-600">
              <tr>
                <th className="px-5 py-3">Invoice</th>
                <th className="px-5 py-3">Product</th>
                <th className="px-5 py-3">Qty</th>
                <th className="px-5 py-3">Total</th>
                <th className="px-5 py-3">Status</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-100">
              {orders.map((o) => (
                <tr key={o.invoiceNumber}>
                  <td className="px-5 py-3 font-mono text-xs text-slate-700">{o.invoiceNumber}</td>
                  <td className="px-5 py-3 font-medium text-slate-800">{o.productName}</td>
                  <td className="px-5 py-3">{o.quantity}</td>
                  <td className="px-5 py-3">₹{o.totalAmount}</td>
                  <td className="px-5 py-3">
                    <span className="px-2 py-0.5 rounded bg-emerald-100 text-emerald-800 text-xs font-semibold">
                      {o.status}
                    </span>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </section>
      </main>
    </div>
  );
}