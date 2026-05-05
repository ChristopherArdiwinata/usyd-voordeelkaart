package bf0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ve0.e0;
import ve0.x;

/* JADX INFO: compiled from: RealResponseBody.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lbf0/h;", "Lve0/e0;", "", "contentTypeString", "", "contentLength", "Ljf0/g;", "source", "<init>", "(Ljava/lang/String;JLjf0/g;)V", "s", "()J", "Lve0/x;", "u", "()Lve0/x;", "G1", "()Ljf0/g;", "c", "Ljava/lang/String;", "d", "J", "e", "Ljf0/g;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h extends e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String contentTypeString;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long contentLength;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final jf0.g source;

    public h(String str, long j11, jf0.g source) {
        s.i(source, "source");
        this.contentTypeString = str;
        this.contentLength = j11;
        this.source = source;
    }

    @Override // ve0.e0
    /* JADX INFO: renamed from: G1, reason: from getter */
    public jf0.g getSource() {
        return this.source;
    }

    @Override // ve0.e0
    /* JADX INFO: renamed from: s, reason: from getter */
    public long getContentLength() {
        return this.contentLength;
    }

    @Override // ve0.e0
    /* JADX INFO: renamed from: u */
    public x getF80721c() {
        String str = this.contentTypeString;
        if (str != null) {
            return x.INSTANCE.b(str);
        }
        return null;
    }
}
