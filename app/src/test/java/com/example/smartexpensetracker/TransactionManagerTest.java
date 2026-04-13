package com.example.smartexpensetracker;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class TransactionManagerTest {
    private TransactionManager manager;

    @Before
    public void setUp() {
        manager = new TransactionManager();
    }

    @Test
    public void testAddTransaction_shouldStoreTransaction() {
        /**
         * Penjelasan test case:
         * * Apa yang diuji: Menambah transaksi baru ke manager.
         * * Input: desc="Gaji", amount=5000, category="Pekerjaan", type=INCOME.
         * * Output yang diharapkan: Jumlah transaksi menjadi 1 dan data transaksi sesuai input.
         */
        manager.addTransaction("Gaji", 5000, "Pekerjaan", Transaction.Type.INCOME);

        List<Transaction> transactions = manager.getAllTransactions();
        assertEquals(1, transactions.size());
        assertEquals("Gaji", transactions.get(0).getDescription());
        assertEquals(5000, transactions.get(0).getAmount());
    }

    @Test
    public void testGetBalance_shouldCalculateIncomeMinusExpense() {
        /**
         * Penjelasan test case:
         * * Apa yang diuji: Perhitungan total saldo dari pemasukan dan pengeluaran.
         * * Input: +10000 (Gaji), -2000 (Makan), -1000 (Transport).
         * * Output yang diharapkan: Saldo akhir = 7000.
         */
        manager.addTransaction("Gaji", 10000, "Pekerjaan", Transaction.Type.INCOME);
        manager.addTransaction("Makan", 2000, "Makanan", Transaction.Type.EXPENSE);
        manager.addTransaction("Transport", 1000, "Transport", Transaction.Type.EXPENSE);

        assertEquals(7000, manager.getBalance());
    }

    @Test
    public void testGetTotalByCategory_shouldReturnSignedTotal() {
        /**
         * Penjelasan test case:
         * * Apa yang diuji: Perhitungan total pada kategori tertentu.
         * * Input: kategori "Makanan" dengan 2 pengeluaran (3000 + 2000), kategori lain diabaikan.
         * * Output yang diharapkan: Total kategori "Makanan" = -5000.
         */
        manager.addTransaction("Belanja", 3000, "Makanan", Transaction.Type.EXPENSE);
        manager.addTransaction("Makan Siang", 2000, "Makanan", Transaction.Type.EXPENSE);
        manager.addTransaction("Gaji", 8000, "Pekerjaan", Transaction.Type.INCOME);

        assertEquals(-5000, manager.getTotalByCategory("Makanan"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testValidateInput_shouldRejectEmptyDescription() {
        /**
         * Penjelasan test case:
         * * Apa yang diuji: Validasi input untuk deskripsi kosong.
         * * Input: desc="", amount=1000, category="Lainnya", type=INCOME.
         * * Output yang diharapkan: IllegalArgumentException.
         */
        manager.addTransaction("", 1000, "Lainnya", Transaction.Type.INCOME);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testValidateInput_shouldRejectNegativeOrZeroAmount() {
        /**
         * Penjelasan test case:
         * * Apa yang diuji: Validasi nominal tidak boleh nol atau negatif.
         * * Input: amount=0.
         * * Output yang diharapkan: IllegalArgumentException.
         */
        manager.addTransaction("Test", 0, "Lainnya", Transaction.Type.EXPENSE);
    }

    @Test
    public void testFilterTransactions_shouldReturnOnlyExpense() {
        /**
         * Penjelasan test case:
         * * Apa yang diuji: Filter transaksi berdasarkan tipe EXPENSE.
         * * Input: 1 transaksi INCOME dan 2 transaksi EXPENSE.
         * * Output yang diharapkan: Hasil filter berisi 2 data, semuanya EXPENSE.
         */
        manager.addTransaction("Gaji", 10000, "Pekerjaan", Transaction.Type.INCOME);
        manager.addTransaction("Makan", 1000, "Makanan", Transaction.Type.EXPENSE);
        manager.addTransaction("Internet", 500, "Utilitas", Transaction.Type.EXPENSE);

        List<Transaction> expenses = manager.filterTransactions(Transaction.Type.EXPENSE);

        assertEquals(2, expenses.size());
        assertTrue(expenses.stream().allMatch(t -> t.getType() == Transaction.Type.EXPENSE));
    }

    @Test
    public void testEdgeCase_filterNullShouldReturnAllTransactions() {
        /**
         * Penjelasan test case:
         * * Apa yang diuji: Edge case ketika filter type bernilai null.
         * * Input: 2 transaksi dengan tipe berbeda dan filter null.
         * * Output yang diharapkan: Semua transaksi dikembalikan.
         */
        manager.addTransaction("Gaji", 6000, "Pekerjaan", Transaction.Type.INCOME);
        manager.addTransaction("Belanja", 1200, "Makanan", Transaction.Type.EXPENSE);

        List<Transaction> result = manager.filterTransactions(null);
        assertEquals(2, result.size());
    }
}
