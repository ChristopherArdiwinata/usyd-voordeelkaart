package com.google.re2j;

/* JADX INFO: loaded from: classes4.dex */
public class PatternSyntaxException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20577b;

    public PatternSyntaxException(String str, String str2) {
        super("error parsing regexp: " + str + ": `" + str2 + "`");
        this.f20576a = str;
        this.f20577b = str2;
    }

    public PatternSyntaxException(String str) {
        super("error parsing regexp: " + str);
        this.f20576a = str;
        this.f20577b = "";
    }
}
