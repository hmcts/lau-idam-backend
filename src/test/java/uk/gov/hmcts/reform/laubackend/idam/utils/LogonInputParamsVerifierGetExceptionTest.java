package uk.gov.hmcts.reform.laubackend.idam.utils;

import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import uk.gov.hmcts.reform.laubackend.idam.dto.LogonInputParamsHolder;
import uk.gov.hmcts.reform.laubackend.idam.exceptions.InvalidRequestException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static uk.gov.hmcts.reform.laubackend.idam.constants.ExceptionMessageConstants.EMAIL_ADDRESS_GET_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.idam.constants.ExceptionMessageConstants.TIMESTAMP_GET_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.idam.constants.ExceptionMessageConstants.USERID_GET_EXCEPTION_MESSAGE;
import static uk.gov.hmcts.reform.laubackend.idam.constants.ExceptionMessageConstants.appendExceptionParameter;
import static uk.gov.hmcts.reform.laubackend.idam.utils.InputParamsVerifier.verifyRequestLogonParamsConditions;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class LogonInputParamsVerifierGetExceptionTest {

    @Test
    void shouldNotVerifyUserId() {
        final String userId = RandomStringUtils.secure().nextAlphanumeric(65);
        final LogonInputParamsHolder inputParamsHolder = new LogonInputParamsHolder(
                userId, null, null, null, null, null);

        final InvalidRequestException exception = assertThrows(
                InvalidRequestException.class, () -> verifyRequestLogonParamsConditions(inputParamsHolder));

        assertThat(exception.getMessage())
                .isEqualTo(appendExceptionParameter(USERID_GET_EXCEPTION_MESSAGE, userId));
        assertThat(exception.getErrorCode())
                .isEqualTo(BAD_REQUEST);
    }

    @Test
    void shouldNotVerifyEmailAddress() {
        final String emailAddress = RandomStringUtils.secure().nextAlphanumeric(71);
        final LogonInputParamsHolder inputParamsHolder = new LogonInputParamsHolder(
                null, emailAddress, null, null, null, null);

        final InvalidRequestException exception = assertThrows(
                InvalidRequestException.class, () -> verifyRequestLogonParamsConditions(inputParamsHolder));

        assertThat(exception.getMessage())
                .isEqualTo(EMAIL_ADDRESS_GET_EXCEPTION_MESSAGE);
        assertThat(exception.getErrorCode())
                .isEqualTo(BAD_REQUEST);
    }

    @Test
    void shouldNotVerifyTimestamp() {
        final String timestamp = "2021-106-23T22:20:05";
        final LogonInputParamsHolder inputParamsHolder = new LogonInputParamsHolder(
                null, null, timestamp, null, null, null);

        final InvalidRequestException exception = assertThrows(
                InvalidRequestException.class, () -> verifyRequestLogonParamsConditions(inputParamsHolder));

        assertThat(exception.getMessage())
                .isEqualTo(appendExceptionParameter(TIMESTAMP_GET_EXCEPTION_MESSAGE, timestamp));
        assertThat(exception.getErrorCode())
                .isEqualTo(BAD_REQUEST);
    }
}
