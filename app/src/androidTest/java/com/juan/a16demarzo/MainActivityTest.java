package com.juan.a16demarzo;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void validarSaludoUsuario() {
        // 1. Escribir en el campo
        onView(withId(R.id.etNombre))
                .perform(typeText("Aprendiz SENA"), closeSoftKeyboard());

        // 2. Clic en el botón
        onView(withId(R.id.btnSaludar))
                .perform(closeSoftKeyboard(), click());

        // 3. Verificar resultado
        onView(withId(R.id.tvResultado))
                .check(matches(withText("Bienvenido, Aprendiz SENA")));
    }
}
