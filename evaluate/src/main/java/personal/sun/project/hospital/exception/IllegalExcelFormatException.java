package personal.sun.project.hospital.exception;

import personal.sun.project.hospital.exception.entity.InvalidCoordinate;

import java.util.List;

public class IllegalExcelFormatException extends CanBeResolvedException {
    private final List<InvalidCoordinate> invalidCells;

    public IllegalExcelFormatException(String message, List<InvalidCoordinate> invalidCells) {
        super(message);
        this.invalidCells = invalidCells;
    }

    public List<InvalidCoordinate> getInvalidCells() {
        return invalidCells;
    }
}
