package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes.dex */
public class JsonProcessingException extends JacksonException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected f f14781a;

    protected JsonProcessingException(String str, f fVar, Throwable th2) {
        super(str, th2);
        this.f14781a = fVar;
    }

    @Override // com.fasterxml.jackson.core.JacksonException
    public f a() {
        return this.f14781a;
    }

    @Override // com.fasterxml.jackson.core.JacksonException
    public String b() {
        return super.getMessage();
    }

    @Override // com.fasterxml.jackson.core.JacksonException
    public Object c() {
        return null;
    }

    protected String d() {
        return null;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "N/A";
        }
        f fVarA = a();
        String strD = d();
        if (fVarA == null && strD == null) {
            return message;
        }
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append(message);
        if (strD != null) {
            sb2.append(strD);
        }
        if (fVarA != null) {
            sb2.append('\n');
            sb2.append(" at ");
            sb2.append(fVarA.toString());
        }
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }

    protected JsonProcessingException(String str) {
        super(str);
    }

    protected JsonProcessingException(String str, f fVar) {
        this(str, fVar, null);
    }
}
