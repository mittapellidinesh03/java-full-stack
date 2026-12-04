package com.execeptionhandling;

class AkhilException extends Exception {
	AkhilException(String s) {
		super(s);
	}
}

public class AmayakException extends AkhilException {

	AmayakException(String s) {
		super(s);
	}

}
