package bll.validators;

/**
 * This interface defines a generic validator for objects of type T.
 */
public interface Validator<T> {

	/**
	 * Validates the given object.
	 * @param t the object to validate
	 * @throws IllegalArgumentException if the object is not valid
	 */
	public void validate(T t);
}
