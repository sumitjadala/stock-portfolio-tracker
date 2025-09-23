
import { create } from 'zustand';

export interface Transaction {
  stockSymbol: string;
  type: string;
  shares: number;
  pricePerShare: number;
  date: string;
  transactionAmount: number;
}

interface TransactionState {
  transactions: Transaction[];
  addTransaction: (transaction: Transaction) => void;
  deleteTransaction: (index: number) => void;
  refreshKey: number;
  triggerRefresh: () => void;
}

export const useTransactionStore = create<TransactionState>((set) => ({
  transactions: [],
  addTransaction: (transaction) =>
    set((state) => ({ transactions: [...state.transactions, transaction] })),
  deleteTransaction: (index) =>
    set((state) => ({ transactions: state.transactions.filter((_, i) => i !== index) })),
  refreshKey: 0,
  triggerRefresh: () => set((state) => ({ refreshKey: state.refreshKey + 1 })),
}));
