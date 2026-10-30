package com.aslistay.rest.common.problem;

/**
 * Fail with Problem-shaped HTTP errors from service catalogs.
 *
 * @author code.papu
 */
public class LocalApiException extends RuntimeException {

	public LocalApiException(int status, String title, String detail) {
		super(detail);

		_status = status;
		_title = title;
		_detail = detail;
	}

	public String getDetail() {
		return _detail;
	}

	public int getStatus() {
		return _status;
	}

	public String getTitle() {
		return _title;
	}

	private final String _detail;
	private final int _status;
	private final String _title;

}
