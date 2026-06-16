package com.example.tests;

import com.microsoft.playwright.assertions.PlaywrightAssertions;
import org.junit.jupiter.api.Test;

class ExampleTest extends BaseTest {
    @Test
    void homePageHasExpectedTitle() {
        page.navigate("/");
        //heyy
        PlaywrightAssertions.assertThat(page).hasTitle("Fast and reliable end-to-end testing for modern web apps | Playwright");
    }

    @Test
    void docsLinkOpensDocumentation() {
        page.navigate("/");
        page.getByRole(com.microsoft.playwright.options.AriaRole.LINK,
                new com.microsoft.playwright.Page.GetByRoleOptions().setName("Docs")).click();

        PlaywrightAssertions.assertThat(page).hasURL(java.util.regex.Pattern.compile(".*/docs/intro"));
    }
}
