package ex3;

/** An expression with two operands; subclasses only say how to combine them. */
public abstract class BinaryExpression implements Expression {

	private final Expression left;
	private final Expression right;

	protected BinaryExpression(Expression left, Expression right) {
		this.left = left;
		this.right = right;
	}

	@Override
	public final int evaluate() {
		return apply(left.evaluate(), right.evaluate());
	}

	protected abstract int apply(int left, int right);
}
