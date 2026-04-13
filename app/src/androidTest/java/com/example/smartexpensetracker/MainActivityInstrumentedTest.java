package com.example.smartexpensetracker;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import android.os.SystemClock;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.FixMethodOrder;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class MainActivityInstrumentedTest {

    private static final long DEMO_STEP_DELAY_MS = 450L;

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule = new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testInvalidInput_shouldNotAddTransaction() {
        /**
         * Penjelasan test case:
         * * Apa yang diuji: Validasi input UI ketika nominal kosong/tidak valid.
         * * Input: desc="Belanja", amount="", category="Makanan", klik tambah.
         * * Output yang diharapkan: Saldo tetap "Total Saldo: 0" dan view tetap tampil.
         */
        onView(withId(R.id.etDescription)).perform(replaceText("Belanja"), closeSoftKeyboard());
        pauseForDemo();
        onView(withId(R.id.etAmount)).perform(replaceText(""), closeSoftKeyboard());
        pauseForDemo();
        onView(withId(R.id.etCategory)).perform(replaceText("Makanan"), closeSoftKeyboard());
        pauseForDemo();
        onView(withId(R.id.btnAdd)).perform(click());
        pauseForDemo();

        onView(withId(R.id.tvBalance)).check(matches(withText("Total Saldo: 0")));
        onView(withId(R.id.tvTransactions)).check(matches(isDisplayed()));
    }

    @Test
    public void testValidInput_shouldUpdateBalance() {
        /**
         * Penjelasan test case:
         * * Apa yang diuji: Integrasi input UI dengan logic TransactionManager saat tambah transaksi.
         * * Input: desc="Gaji", amount="10000", category="Pekerjaan", type=Pemasukan.
         * * Output yang diharapkan: Text total saldo menampilkan "Total Saldo: 10000".
         */
        onView(withId(R.id.etDescription)).perform(replaceText("Gaji"), closeSoftKeyboard());
        pauseForDemo();
        onView(withId(R.id.etAmount)).perform(replaceText("10000"), closeSoftKeyboard());
        pauseForDemo();
        onView(withId(R.id.etCategory)).perform(replaceText("Pekerjaan"), closeSoftKeyboard());
        pauseForDemo();
        onView(withId(R.id.rbIncome)).perform(click());
        pauseForDemo();
        onView(withId(R.id.btnAdd)).perform(click());
        pauseForDemo();

        onView(withId(R.id.tvBalance)).check(matches(withText("Total Saldo: 10000")));
    }

    private void pauseForDemo() {
        SystemClock.sleep(DEMO_STEP_DELAY_MS);
    }
}
