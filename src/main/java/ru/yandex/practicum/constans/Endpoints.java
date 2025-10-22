package ru.yandex.practicum.constans;

public enum Endpoints {

    HOME_PAGE("https://stellarburgers.education-services.ru/"),
    REGISTRATION_PAGE("https://stellarburgers.education-services.ru/register"),
    LOGIN_PAGE("https://stellarburgers.education-services.ru/login"),
    PERSONAL_ACCOUNT_PAGE("https://stellarburgers.education-services.ru/account/profile"),
    PASSWORD_RECOVERY_PAGE("https://stellarburgers.education-services.ru/forgot-password");

    private final String url;

    Endpoints(String url) {

        this.url = url;
    }

    @Override
    public String toString() {

        return url;
    }
}
