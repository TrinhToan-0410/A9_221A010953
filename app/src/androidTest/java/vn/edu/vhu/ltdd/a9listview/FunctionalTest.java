package vn.edu.vhu.ltdd.a9listview;
import androidx.test.core.app.ActivityScenario;
import org.junit.Test;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static org.hamcrest.Matchers.*;
public class FunctionalTest {
 @Test public void addFilterDelete() {
  try(ActivityScenario<MainActivity> s=ActivityScenario.launch(MainActivity.class)) {
   onView(withId(R.id.tvThongKe)).check(matches(withText(containsString("5 món"))));
   onView(withId(R.id.edtTen)).perform(replaceText("Mon test"),closeSoftKeyboard());
   onView(withId(R.id.edtGia)).perform(replaceText("10000"),closeSoftKeyboard());
   onView(withId(R.id.edtTen)).check(matches(withText("Mon test")));
   onView(withId(R.id.edtGia)).check(matches(withText("10000")));
   android.os.SystemClock.sleep(500);
   onView(withId(R.id.btnThem)).perform(click());
   onView(withId(R.id.tvThongKe)).check(matches(withText(allOf(containsString("6 món"),containsString("200.000")))));
   onView(withId(R.id.edtTim)).perform(replaceText("Mon test"),closeSoftKeyboard());
   s.recreate();
   onView(withId(R.id.edtTim)).check(matches(withText("Mon test")));
   onView(withId(R.id.tvThongKe)).check(matches(withText(containsString("6 món"))));
   onData(anything()).inAdapterView(withId(R.id.lvMonAn)).atPosition(0).perform(longClick());
   onView(withId(R.id.tvTrong)).check(matches(withText("Không tìm thấy món phù hợp")));
   onView(withId(R.id.tvThongKe)).check(matches(withText(allOf(containsString("5 món"),containsString("190.000")))));
   s.recreate();
   onView(withId(R.id.tvThongKe)).check(matches(withText(containsString("5 món"))));
  }
 }
 @Test public void emptyNameValidation() {
  try(ActivityScenario<MainActivity> s=ActivityScenario.launch(MainActivity.class)) {
   onView(withId(R.id.btnThem)).perform(click());
   onView(withId(R.id.edtTen)).check(matches(hasErrorText("Chưa nhập tên món")));
  }
 }
}
