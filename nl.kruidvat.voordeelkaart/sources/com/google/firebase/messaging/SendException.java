package com.google.firebase.messaging;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class SendException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19669a;

    SendException(String str) {
        super(str);
        this.f19669a = a(str);
    }

    private int a(String str) {
        if (str == null) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        lowerCase.getClass();
        switch (lowerCase) {
        }
        return 0;
    }
}
