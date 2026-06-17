**Test Plan for Migrated Java Project**

**Unit Test Inventory**

1. `ProjectApplication`:
	* `main` method: assert `SpringApplication.run` is called with correct arguments
2. `AttendanceController`:
	* `buildSummary` method: assert correct string formatting
	* `sendAttendanceEmailHtml` method: assert correct email service usage
3. `AttendanceCronPM`:
	* `sendDailyEmail` method: assert correct attendance controller usage

**Automated Test Plan**

1. Integration Tests:
	* Test SOAP client and parser interactions
	* Test email service interactions
	* Test weekly attendance report service interactions
2. API Tests:
	* Test attendance API endpoints (e.g., GET /api/attendance)
	* Test attendance API error handling (e.g., 404, 500)
3. Regression Suite:
	* Test attendance controller methods (e.g., `sendAttendanceEmailHtml`)
	* Test attendance service methods (e.g., `getAttendanceRecords`)

**Manual Test Cases**

1. Top User Flows:
	* User logs in and views attendance records
	* User submits attendance record and receives confirmation email
	* User views weekly attendance report
2. Edge Cases:
	* User attempts to submit invalid attendance record
	* User attempts to view non-existent attendance record

**Version-Migration Focus**

1. Dependency version changes:
	* Test Spring Boot version compatibility
	* Test Java version compatibility
2. Runtime version changes:
	* Test Java runtime version compatibility
	* Test database version compatibility (if applicable)
3. Breaking tests:
	* Test SOAP client and parser interactions with new SOAP version
	* Test email service interactions with new email provider
	* Test weekly attendance report service interactions with new report format