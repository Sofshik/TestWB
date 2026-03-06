package pages;

import com.codeborne.selenide.Condition;

import java.time.temporal.ChronoUnit;

public class BasePage {

    /**
     * Проверяет видимость элемента
     */
    public boolean isElementVisible(com.codeborne.selenide.SelenideElement element) {
        try {
            element.should(Condition.visible);
            return true;
        } catch (com.codeborne.selenide.ex.ElementNotFound e) {
            return false;
        }
    }

    /**
     * Ожидает видимости элемента с таймаутом по умолчанию
     */
    public void waitForElementVisibility(com.codeborne.selenide.SelenideElement element) {
        element.should(com.codeborne.selenide.Condition.visible, java.time.Duration.of(5, ChronoUnit.SECONDS));
    }


    /**
     * Выполняет клик по элементу с обработкой ожидания
     */
    public void clickElement(com.codeborne.selenide.SelenideElement element) {
        element.click();
    }
}
