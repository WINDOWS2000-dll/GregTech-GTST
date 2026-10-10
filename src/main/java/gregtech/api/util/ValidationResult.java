package gregtech.api.util;

public record ValidationResult<T> (EnumValidationResult type, T result) {

    public static <T> ValidationResult<T> newResult(EnumValidationResult result, T value) {
        return new ValidationResult<>(result, value);
    }
}
