package com.example.CRUDSpringBootDemo.user.validation;

import com.example.CRUDSpringBootDemo.core.exceptions.CRUDExceptions;
import com.example.CRUDSpringBootDemo.core.exceptions.HelperUtils;
import com.example.CRUDSpringBootDemo.user.dto.request.UserListRequest;
import org.springframework.stereotype.Component;

/**
 * UserListValidation - second level (manual) validation for user list requests.
 * Stops at the first failing rule and throws one specific CRUDException.
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 28, 2026
 * @version 1.0.0
 */
@Component
public class UserListValidation {

    private static final int MAX_PAGE_SIZE = 100;

    /**
     * Validates the list request: page number, then page size.
     *
     * @param request the user list request
     * @throws com.example.CRUDSpringBootDemo.core.exceptions.CRUDException with status 400 for the first failing rule
     */
    public void validate(UserListRequest request) {
        validatePage(request.getPage());
        validateSize(request.getSize());
    }

    /**
     * Checks that the page number is not negative.
     *
     * @param page the page number to check
     */
    private void validatePage(int page) {
        if (page < 0) {
            throw HelperUtils.getException(CRUDExceptions.INVALID_PAGE_NUMBER);
        }
    }

    /**
     * Checks that the page size is between 1 and the maximum allowed size.
     *
     * @param size the page size to check
     */
    private void validateSize(int size) {
        if (size < 1 || size > MAX_PAGE_SIZE) {
            throw HelperUtils.getException(CRUDExceptions.INVALID_PAGE_SIZE);
        }
    }
}
