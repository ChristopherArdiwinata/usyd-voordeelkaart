package androidx.media3.common;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class ParserException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7816b;

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        String message = super.getMessage();
        StringBuilder sb2 = new StringBuilder();
        if (message != null) {
            str = message + " ";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("{contentIsMalformed=");
        sb2.append(this.f7815a);
        sb2.append(", dataType=");
        sb2.append(this.f7816b);
        sb2.append("}");
        return sb2.toString();
    }
}
