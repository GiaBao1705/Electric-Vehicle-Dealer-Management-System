package org.evm.lib;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {

    // ========== Register ==========
    EMAIL_ALREADY_EXIST(1000, "Email already in use", HttpStatus.BAD_REQUEST),
    STUDENT_CODE_ALREADY_EXIST(1001, "Student code already exists", HttpStatus.BAD_REQUEST),
    INVALID_MAJOR_ID(1002, "Invalid major ID", HttpStatus.BAD_REQUEST),
    DEFAULT_ROLE_NOT_FOUND(1003, "Default role not found", HttpStatus.INTERNAL_SERVER_ERROR),
    DUPLICATE_CLUB_REGISTRATION(1004, "You have already applied to join this club", HttpStatus.BAD_REQUEST),
    INVALID_EMAIL(1005, "Invalid Email", HttpStatus.BAD_REQUEST),
    INVALID_PASSWORD(1006, "Invalid Password", HttpStatus.BAD_REQUEST),
    INVALID_PHONE_NUMBER(1007, "Invalid Phone Number", HttpStatus.BAD_REQUEST),
    ALREADY_MENTOR(1008, "User Already is Mentor", HttpStatus.BAD_REQUEST),
    INVALID_FILE_FORMAT(1009, "Invalid file format", HttpStatus.BAD_REQUEST),
    INVALID_MENTOR_STATUS(1010, "Invalid Mentor Status", HttpStatus.BAD_REQUEST),
    EMAIL_ALREADY_EXISTS(1011, "Email already exists", HttpStatus.BAD_REQUEST),
    INVALID_ROLE(1012, "Invalid role", HttpStatus.BAD_REQUEST),
    DATABASE_ERROR(1013, "Database error", HttpStatus.BAD_REQUEST),
    STUDENT_VERIFICATION_FAILED(1014, "Xác thực thất bại, vui lòng làm lại", HttpStatus.BAD_REQUEST),
    STUDENT_NOT_VERIFIED(1015, "Bạn cần xác thực sinh viên để thực hiện hành động này.", HttpStatus.BAD_REQUEST),

    // ========== OTP ==========
    EMAIL_NOT_FOUND(1004, "User not found", HttpStatus.NOT_FOUND),
    EMAIL_ALREADY_VERIFIED(1005, "Email is already verified", HttpStatus.BAD_REQUEST),
    OTP_NOT_FOUND(1006, "No OTP found for this email", HttpStatus.BAD_REQUEST),
    OTP_EXPIRED(1007, "OTP has expired", HttpStatus.BAD_REQUEST),
    OTP_INVALID(1008, "Invalid OTP", HttpStatus.BAD_REQUEST),
    EMAIL_SENDING_FAILED(1009, "Failed to send OTP email", HttpStatus.INTERNAL_SERVER_ERROR),

    // ========== Login ==========
    INVALID_CREDENTIALS(1010, "Invalid email or password", HttpStatus.UNAUTHORIZED),
    ACCOUNT_NOT_FOUND_OR_INACTIVE(1011, "Account is inactive or not found", HttpStatus.UNAUTHORIZED),
    ACCOUNT_NOT_VERIFY(1012, "This account has not been verified", HttpStatus.UNAUTHORIZED),
    TOKEN_INVALID(1013, "Invalid token", HttpStatus.BAD_REQUEST),
    // 401 - Unauthorized
    UNAUTHORIZED(1014, "The user is not logged in or the session has expired.", HttpStatus.BAD_REQUEST),
    INVALID_EMAIL_DOMAIN(1015, "Only emails with @fpt.edu.vn or @fe.edu.vn are allowed.", HttpStatus.BAD_REQUEST),
    PASSWORD_CONFIRM_NOT_MATCH(1016, "Password confirmation does not match", HttpStatus.BAD_REQUEST),

    // ========== Club ==========
    CLUB_NOT_FOUND(2000, "Club not found", HttpStatus.NOT_FOUND),
    CLUB_STATUS_INVALID(2001, "Only club leaders can perform this action", HttpStatus.BAD_REQUEST),
    CLUB_STATUS_INVALID2(2001, "Club status is not APPROVED", HttpStatus.BAD_REQUEST),
    STUDENT_CODE_REQUIRED(2002, "StudentCode cannot be blank", HttpStatus.BAD_REQUEST),
    EMAIL_REQUIRED(2003, "Email cannot be blank", HttpStatus.BAD_REQUEST),
    NOT_YOUR_CLUB(2004, "You do not have access to this club.", HttpStatus.BAD_REQUEST),
    ALREADY_CREATED_CLUB(2005, "You have already submitted a club creation request", HttpStatus.BAD_REQUEST),
    MENTOR_NOT_ASSIGNED_FOR_CLUB(2006, "You are not the assigned mentor for this club.", HttpStatus.BAD_REQUEST),
    NO_ASSIGNED_CLUBS(2007, "You are not currently assigned to manage any club.", HttpStatus.BAD_REQUEST),

    // ========== Role & Auth ==========
    USER_NOT_FOUND(1002, "User not found", HttpStatus.NOT_FOUND),
    ROLE_NOT_FOUND(1002, "Role not found", HttpStatus.NOT_FOUND),
    UNAUTHORIZED_MENTOR(1003, "User is not authorized as a mentor", HttpStatus.FORBIDDEN),
    UNAUTHORIZED_ADMIN(1004, "User is not authorized as an admin", HttpStatus.FORBIDDEN),
    NO_CHECKIN_PERMISSION(1005, "You do not have CHECKIN permission for this event", HttpStatus.FORBIDDEN),

    // ========== Blog ==========
    BLOG_DENIED(3001, "You are not allowed to access blogs from other clubs.", HttpStatus.FORBIDDEN),
    MISSING_TITLE(3002, "Title cannot be blank.", HttpStatus.BAD_REQUEST),
    MISSING_CONTENT(3003, "Content cannot be blank.", HttpStatus.BAD_REQUEST),
    MISSING_THUMBNAIL(3004, "Thumbnail cannot be blank.", HttpStatus.BAD_REQUEST),
    FILE_UPLOAD_ERROR(3005, "File or image upload failed.", HttpStatus.BAD_REQUEST),
    PERMISSION_DENIED4(3006, "This post is not part of the club you have joined.", HttpStatus.BAD_REQUEST),

    // ========== Membership ==========
    MEMBERSHIP_NOT_FOUND(4000, "Membership not found", HttpStatus.NOT_FOUND),
    NOT_CLUB_LEADER(4001, "Only club leaders can perform this action", HttpStatus.FORBIDDEN),
    DUPLICATE_MEMBERSHIP_ROLE(4002, "User already has a role in this club", HttpStatus.BAD_REQUEST),
    MEMBERSHIP_ALREADY_APPROVED(4003, "This membership is already approved", HttpStatus.BAD_REQUEST),
    MEMBERSHIP_ALREADY_REJECTED(4004, "This membership is already rejected", HttpStatus.BAD_REQUEST),
    MEMBERSHIP_OTHER_CLUB(4005, "Members of other clubs do not have permission.", HttpStatus.BAD_REQUEST),
    MEMBERSHIP_NOT_PENDING(4006, "This membership is not pending status.", HttpStatus.BAD_REQUEST),
    USER_NOT_MEMBER_OF_CLUB(4007, "This user is not member of club.", HttpStatus.BAD_REQUEST),

    // ========== Payment ==========
    TICKET_UNAVAILABLE(5001, "Ticket is not available", HttpStatus.BAD_REQUEST),
    CLUB_MEMBER_ONLY(5002, "Only Club member can join this event", HttpStatus.BAD_REQUEST),
    TICKET_NOT_FOUND(5003, "This event does not have ticket", HttpStatus.NOT_FOUND),
    TICKET_REQUIRED(5004, "This event requires a ticket to be selected.", HttpStatus.BAD_REQUEST),
    TICKET_CONSTRAINT_VIOLATION(5004, "Ticket is not active or no longer available.", HttpStatus.BAD_REQUEST),
    DUPLICATE_REGISTRATION(5005, "User already registered for this event", HttpStatus.BAD_REQUEST),
    QRCODE_FAILED(5006, "QR code not generated yet", HttpStatus.BAD_REQUEST),
    NOT_JOIN_EVENT(5007, "You have not registered for this event", HttpStatus.BAD_REQUEST),
    ACC_NOT_FOUND(5008, "User have not registered for this event", HttpStatus.NOT_FOUND),
    TICKET_NOT_BELONG_TO_EVENT(5009, "Ticket does not belong to the selected event", HttpStatus.BAD_REQUEST),
    PERMISSION_DENIED_2(5010, "This function must be accessed by MENTOR, ADMIN, ORGANIZER, or CLUBLEADER. ",
            HttpStatus.BAD_REQUEST),
    PAYMENT_PENDING(5011, "You have registered and are awaiting payment. Please complete before registering again. ",
            HttpStatus.BAD_REQUEST),
    MISSING_BANK_INFO(5012, "Bank information is incomplete or missing a required field. ", HttpStatus.BAD_REQUEST),
    NOT_ELIGIBLE_FOR_REFUND(5013, "This registration is not eligible for a refund. ", HttpStatus.BAD_REQUEST),
    DUPLICATE_REFUND_REQUEST(5014, "A refund request has been submitted previously. ", HttpStatus.BAD_REQUEST),
    CANCELLATION_DEADLINE_PASSED(5015, "The cancellation deadline has passed (2 days before the event).",
            HttpStatus.BAD_REQUEST),
    NO_ORDERS_FOUND(5016, "No orders found for this user", HttpStatus.NOT_FOUND),
    NO_TICKETS_FOUND(5017, "No tickets found for this user", HttpStatus.NOT_FOUND),
    NO_PARTICIPANTS_FOUND(5018, "No participant found for this event", HttpStatus.NOT_FOUND),

    // 404 - Not Found
    REGISTRATION_NOT_FOUND(5016, "The registration information does not exist.", HttpStatus.NOT_FOUND),
    REGISTRATION_FORBIDDEN(5018, "You are not authorized to cancel this registration.", HttpStatus.BAD_REQUEST),
    RELATED_ENTITY_NOT_FOUND(5017, "The related data is incomplete or does not exist.", HttpStatus.NOT_FOUND),
    EVENT_REGISTRATION_NOT_FOUND(5018, "event registration not found", HttpStatus.NOT_FOUND),

    // ========== Event ==========
    EVENT_NOT_FOUND(6001, "Event not found", HttpStatus.NOT_FOUND),
    PERMISSION_DENIED(6002, "You do not have permission to use this", HttpStatus.BAD_REQUEST),
    EVENT_DENIED(6009, "You are not the event organizer of this event.", HttpStatus.BAD_REQUEST),
    ROLE_ALREADY_ASSIGNED(6003, "User already has role in event", HttpStatus.BAD_REQUEST),
    VALIDATION_FAILED_EVENT(6004, "Event does not have a valid club", HttpStatus.BAD_REQUEST),
    NOT_IN_CLUB(6005, "You are not a member of the club.", HttpStatus.BAD_REQUEST),
    NOT_ASSIGNED_MENTOR(6006, "Mentor is not assigned to this club", HttpStatus.BAD_REQUEST),
    INVALID_EVENT_STATUS(6007, "invalid event status", HttpStatus.BAD_REQUEST),
    INVALID_EVENT_TRANSITION(6010, "Event state transitions are not allowed in the flow.", HttpStatus.BAD_REQUEST),
    INVALID_REQUEST(6008, "Invalid request parameters", HttpStatus.BAD_REQUEST),
    NOT_ORGANIZER(6011, "You are not the organizer of the event.", HttpStatus.BAD_REQUEST),
    INVALID_LINK(6012, "Online events must include a valid meeting link (starting with http/https)",
            HttpStatus.BAD_REQUEST),
    FILE_UPLOAD_FAILED(6013, "file upload failed", HttpStatus.BAD_REQUEST),
    MISSING_LAB_DETAILS(6014, "Facility request details are required when useLab = true", HttpStatus.BAD_REQUEST),
    EVENT_REPORT_NOT_FOUND(6015, "Event report not found", HttpStatus.NOT_FOUND),

    // ========== QRCode ==========
    INVALID_QR_CODE(1000, "Invalid QR code", HttpStatus.BAD_REQUEST),
    // ========== product ==========
    PRODUCT_CONSTRAINT_VIOLATION(7000, "Product is not active or out of stock", HttpStatus.BAD_REQUEST),

    // RATING
    INVALID_PERIOD(7001, "Invalid period format.", HttpStatus.BAD_REQUEST),

    // ========== Task ==========
    NOT_PARTICIPATING_EVENT(8001, "This user not have role in this event", HttpStatus.NOT_FOUND),
    UNSUPPORTED_FILE_TYPE(8002, "Unsupported file type", HttpStatus.BAD_REQUEST),
    MISSING_TASK_ID(8003, "Missing task ID", HttpStatus.BAD_REQUEST),
    EMPTY_COMMENT_CONTENT(8004, "Comment content must not be empty", HttpStatus.BAD_REQUEST),

    // ========== Event Feedback ==========
    EVENT_NOT_COMPLETED(9001, "Event not completed", HttpStatus.BAD_REQUEST),
    FEEDBACK_ALREADY_SUBMITTED(9001, "You have submitted feedback for this event", HttpStatus.BAD_REQUEST),
    FEEDBACK_NOT_FOUND(9001, "No feedback found", HttpStatus.BAD_REQUEST),
    FEEDBACK_DELETED(9001, "Feedback has been deleted", HttpStatus.BAD_REQUEST),

    // ========== CLUB PLAN ==========
    PLAN_NAME_REQUIRED(11001, "Plan name is required", HttpStatus.BAD_REQUEST),
    PLAN_SEMESTER_REQUIRED(11002, "Plan semester is required", HttpStatus.BAD_REQUEST),
    PLAN_YEAR_INVALID(11003, "Plan year is invalid, must be not null and bigger than 2000", HttpStatus.BAD_REQUEST),
    PLAN_CLUB_ID_REQUIRED(11004, "Club id is required", HttpStatus.BAD_REQUEST),
    DUPLICATE_PLAN(11005, "There are plans for this semester and year", HttpStatus.BAD_REQUEST),
    CLUB_PLAN_NOT_FOUND(11006, "Club plan not found", HttpStatus.NOT_FOUND),
    PLAN_STATUS_INVALID(11007, "plan status invalid", HttpStatus.BAD_REQUEST),

    ENTITY_NOT_FOUND(1000, "Entity not found", HttpStatus.NOT_FOUND),
    VALIDATION_FAILED(1001, "Validation failed", HttpStatus.BAD_REQUEST),
    CONSTRAINT_VIOLATION(1002, "Constraint violation", HttpStatus.BAD_REQUEST),
    ACCESS_DENIED(1003, "You do not have permission to access this function.", HttpStatus.FORBIDDEN),
    INTERNAL_SERVER_ERROR(9999, "Internal server error", HttpStatus.INTERNAL_SERVER_ERROR),
    TASK_NOT_FOUND(1003, "No tasks available for this event", HttpStatus.NOT_FOUND);

    private final int code;
    private final String message;
    private final HttpStatus status;

    ErrorCode(int code, String message, HttpStatus status) {
        this.code = code;
        this.message = message;
        this.status = status;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
