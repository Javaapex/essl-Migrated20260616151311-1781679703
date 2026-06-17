package com.example.project.model;

import com.example.project.model.AttendanceSoapData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AttendanceSoapDataTest {

    @Mock
    private DateTimeFormatter formatter;

    @InjectMocks
    private AttendanceSoapData attendanceSoapData;

    @BeforeEach
    void setup() {
        attendanceSoapData = new AttendanceSoapData();
    }

    @Test
    void testGetUserId() {
        // Arrange
        String expectedUserId = "testUser";
        attendanceSoapData.setUserId(expectedUserId);

        // Act
        String actualUserId = attendanceSoapData.getUserId();

        // Assert
        assertThat(actualUserId).isEqualTo(expectedUserId);
    }

    @Test
    void testGetUserIdNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceSoapData.getUserId());
    }

    @Test
    void testGetUserName() {
        // Arrange
        String expectedUserName = "testUser";
        attendanceSoapData.setUserName(expectedUserName);

        // Act
        String actualUserName = attendanceSoapData.getUserName();

        // Assert
        assertThat(actualUserName).isEqualTo(expectedUserName);
    }

    @Test
    void testGetUserNameNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceSoapData.getUserName());
    }

    @Test
    void testGetTimeStamp() {
        // Arrange
        String expectedTimeStamp = "2025-11-25T10:41:50";
        attendanceSoapData.setTimeStamp(expectedTimeStamp);

        // Act
        String actualTimeStamp = attendanceSoapData.getTimeStamp();

        // Assert
        assertThat(actualTimeStamp).isEqualTo(expectedTimeStamp);
    }

    @Test
    void testGetTimeStampNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceSoapData.getTimeStamp());
    }

    @Test
    void testGetDirection() {
        // Arrange
        String expectedDirection = "testDirection";
        attendanceSoapData.setDirection(expectedDirection);

        // Act
        String actualDirection = attendanceSoapData.getDirection();

        // Assert
        assertThat(actualDirection).isEqualTo(expectedDirection);
    }

    @Test
    void testGetDirectionNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceSoapData.getDirection());
    }

    @Test
    void testGetTimeAsDateTime() {
        // Arrange
        String expectedTime = "2025-11-25T10:41:50";
        attendanceSoapData.setTimeStamp(expectedTime);

        // Act
        LocalDateTime actualTime = attendanceSoapData.getTimeAsDateTime();

        // Assert
        assertThat(actualTime).isEqualTo(LocalDateTime.parse(expectedTime));
    }

    @Test
    void testGetTimeAsDateTimeNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceSoapData.getTimeAsDateTime());
    }

    @Test
    void testGetTimeOnly() {
        // Arrange
        String expectedTime = "10:41";
        String expectedTimeAsDateTime = "2025-11-25T10:41:50";
        attendanceSoapData.setTimeStamp(expectedTimeAsDateTime);

        // Act
        String actualTime = attendanceSoapData.getTimeOnly();

        // Assert
        assertThat(actualTime).isEqualTo(expectedTime);
    }

    @Test
    void testGetTimeOnlyNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceSoapData.getTimeOnly());
    }

    @Test
    void testToString() {
        // Arrange
        String expectedString = "testUser | 2025-11-25T10:41:50 | testDirection";
        String expectedUserId = "testUser";
        String expectedTime = "2025-11-25T10:41:50";
        String expectedDirection = "testDirection";
        attendanceSoapData.setUserId(expectedUserId);
        attendanceSoapData.setTimeStamp(expectedTime);
        attendanceSoapData.setDirection(expectedDirection);

        // Act
        String actualString = attendanceSoapData.toString();

        // Assert
        assertThat(actualString).isEqualTo(expectedString);
    }

    @Test
    void testToStringNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceSoapData.toString());
    }
}