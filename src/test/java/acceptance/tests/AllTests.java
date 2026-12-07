package acceptance.tests;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

/** Regression suite: groups the story test classes (one class per user story). */
@RunWith(Suite.class)
@Suite.SuiteClasses({
        AddProjectTest.class,
        RegisterToProjectTest.class
})
public class AllTests {
}
