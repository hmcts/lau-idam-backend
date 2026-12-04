package uk.gov.hmcts.reform.laubackend.idam.utils;

import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import uk.gov.hmcts.reform.laubackend.idam.dto.LogonLog;
import uk.gov.hmcts.reform.laubackend.idam.exceptions.InvalidRequestException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.TestInstance.Lifecycle.PER_CLASS;
import static uk.gov.hmcts.reform.laubackend.idam.constants.ExceptionMessageConstants.EMAIL_ADDRESS_POST_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.idam.constants.ExceptionMessageConstants.IPADDRESS_POST_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.idam.constants.ExceptionMessageConstants.LOGIN_STATE_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.idam.constants.ExceptionMessageConstants.SERVICE_POST_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.idam.constants.ExceptionMessageConstants.TIMESTAMP_POST_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.idam.constants.ExceptionMessageConstants.USERID_POST_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.idam.constants.ExceptionMessageConstants.appendExceptionParameter;
import static uk.gov.hmcts.reform.laubackend.idam.utils.InputParamsVerifier.verifyRequestLogonLogParamsConditions;

@TestInstance(PER_CLASS)
class InputParamsVerifierTest {

    @Test
    void shouldNotVerifyUserIdForLogonLog() {
        final String userId = RandomStringUtils.secure().nextAlphanumeric(65);
        final LogonLog logonLog = new LogonLog();
        logonLog.setUserId(userId);

        final InvalidRequestException exception = assertThrows(
                InvalidRequestException.class, () -> verifyRequestLogonLogParamsConditions(logonLog));

        assertThat(exception.getMessage())
                .isEqualTo(appendExceptionParameter(USERID_POST_EXCEPTION_MESSAGE, userId));
    }

    @Test
    void shouldNotVerifyEmailAddressForLogonLog() {
        final LogonLog logonLog = new LogonLog();
        logonLog.setEmailAddress(RandomStringUtils.secure().nextAlphanumeric(71));

        final InvalidRequestException exception = assertThrows(
                InvalidRequestException.class, () -> verifyRequestLogonLogParamsConditions(logonLog));

        assertThat(exception.getMessage())
                .isEqualTo(EMAIL_ADDRESS_POST_EXCEPTION_MESSAGE);
    }


    @Test
    void shouldNotVerifyLoginStateForLogonLog() {
        final LogonLog logonLog = new LogonLog();
        logonLog.setLoginState("some random stuff");

        final InvalidRequestException exception = assertThrows(
                InvalidRequestException.class, () -> verifyRequestLogonLogParamsConditions(logonLog));

        assertThat(exception.getMessage())
                .isEqualTo(LOGIN_STATE_EXCEPTION_MESSAGE);
    }

    @Test
    void shouldNotVerifyServiceForLogonLog() {
        final String service = RandomStringUtils.secure().nextAlphanumeric(71);
        final LogonLog logonLog = new LogonLog();
        logonLog.setService(service);

        final InvalidRequestException exception = assertThrows(
                InvalidRequestException.class, () -> verifyRequestLogonLogParamsConditions(logonLog));

        assertThat(exception.getMessage())
                .isEqualTo(appendExceptionParameter(SERVICE_POST_EXCEPTION_MESSAGE, service));
    }

    @Test
    void shouldNotVerifyIpaddressForLogonLog() {
        final LogonLog logonLog = new LogonLog();
        logonLog.setIpAddress(RandomStringUtils.secure().nextAlphanumeric(71));

        final InvalidRequestException exception = assertThrows(
                InvalidRequestException.class, () -> verifyRequestLogonLogParamsConditions(logonLog));

        assertThat(exception.getMessage())
                .isEqualTo(IPADDRESS_POST_EXCEPTION_MESSAGE);
    }

    @Test
    void shouldNotVerifyTimestampForLogon() {
        final String timestamp = "2021-106-23T22:20:05";
        final LogonLog logonLog = new LogonLog();
        logonLog.setTimestamp(timestamp);

        final InvalidRequestException exception = assertThrows(
                InvalidRequestException.class, () -> verifyRequestLogonLogParamsConditions(logonLog));

        assertThat(exception.getMessage())
                .isEqualTo(appendExceptionParameter(TIMESTAMP_POST_EXCEPTION_MESSAGE, timestamp));
    }

}
