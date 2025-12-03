package com.example.calculatorapp;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.rule.ActivityTestRule;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;

@RunWith(AndroidJUnit4.class)
public class MainActivityUITest {

    @Rule
    public ActivityTestRule<MainActivity> rule =
            new ActivityTestRule<>(MainActivity.class);

    @Test
    public void testDisplayExists() {
        onView(withId(R.id.txtDisplay))
                .check(matches(isDisplayed()));
    }

    @Test
    public void testSimpleAdditionUI() {
        // 7 + 5 = 12
        onView(withId(R.id.btn7)).perform(click());
        onView(withId(R.id.btnPlus)).perform(click());
        onView(withId(R.id.btn5)).perform(click());
        onView(withId(R.id.btnEqual)).perform(click());

        onView(withId(R.id.txtDisplay))
                .check(matches(withText("12")));
    }

    @Test
    public void testClearButton() {
        onView(withId(R.id.btn9)).perform(click());
        onView(withId(R.id.btnClear)).perform(click());

        onView(withId(R.id.txtDisplay))
                .check(matches(withText("0")));
    }

    @Test
    public void testSqrtUI() {
        onView(withId(R.id.btn9)).perform(click());
        onView(withId(R.id.btnSqrt)).perform(click());

        onView(withId(R.id.txtDisplay))
                .check(matches(withText("3.0")));
    }
}
