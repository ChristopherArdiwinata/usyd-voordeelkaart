package kotlin;

import com.adyen.threeds2.R;
import java.io.File;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import u4.e;
import u4.f;

/* JADX INFO: renamed from: n10.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PdfReaderState.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b'\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R/\u0010\u001b\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00138@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00048@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u001eR+\u0010&\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020 8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R4\u0010,\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020'8@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R/\u00101\u001a\u0004\u0018\u00010-2\b\u0010\u0014\u001a\u0004\u0018\u00010-8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0016\u001a\u0004\b!\u0010.\"\u0004\b/\u00100R/\u00107\u001a\u0004\u0018\u0001022\b\u0010\u0014\u001a\u0004\u0018\u0001028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\u0016\u001a\u0004\b3\u00104\"\u0004\b5\u00106R+\u0010=\u001a\u0002082\u0006\u0010\u0014\u001a\u0002088@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010\u0016\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0013\u0010>\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b?\u0010\u0012R\u0011\u0010A\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b@\u0010#R\u0013\u0010B\u001a\u0004\u0018\u00010-8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010.R\u0011\u0010D\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bC\u0010\u0012\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006E"}, d2 = {"Ln10/g;", "", "Ln10/h;", "resource", "", "isZoomEnable", "isAccessibleEnable", "<init>", "(Ln10/h;ZZ)V", "Ll30/j0;", "a", "()V", "Ln10/h;", "j", "()Ln10/h;", "b", "Z", "l", "()Z", "", "<set-?>", "c", "Lz3/i2;", "d", "()Ljava/lang/Throwable;", "o", "(Ljava/lang/Throwable;)V", "mError", "f", "setMIsZoomEnable$bouquet_release", "(Z)V", "mIsZoomEnable", "", "e", "g", "()F", "r", "(F)V", "mScale", "Lu4/e;", "h", "()J", "s", "(J)V", "offset", "Ljava/io/File;", "()Ljava/io/File;", "p", "(Ljava/io/File;)V", "mFile", "Ln10/c;", "i", "()Ln10/c;", "t", "(Ln10/c;)V", "pdfRender", "", "getMLoadPercent$bouquet_release", "()I", "q", "(I)V", "mLoadPercent", "error", "n", "k", "scale", "file", "m", "isLoaded", "bouquet_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC2478g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC2479h resource;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isAccessibleEnable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 mError;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 mIsZoomEnable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 mScale;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 offset;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 mFile;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 pdfRender;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 mLoadPercent;

    public AbstractC2478g(AbstractC2479h resource, boolean z11, boolean z12) {
        s.i(resource, "resource");
        this.resource = resource;
        this.isAccessibleEnable = z12;
        this.mError = C3886n5.e(null, null, 2, null);
        this.mIsZoomEnable = C3886n5.e(Boolean.valueOf(z11), null, 2, null);
        this.mScale = C3886n5.e(Float.valueOf(1.0f), null, 2, null);
        this.offset = C3886n5.e(e.d(f.a(0.0f, 0.0f)), null, 2, null);
        this.mFile = C3886n5.e(null, null, 2, null);
        this.pdfRender = C3886n5.e(null, null, 2, null);
        this.mLoadPercent = C3886n5.e(0, null, 2, null);
    }

    public final void a() {
        C2474c c2474cI = i();
        if (c2474cI != null) {
            c2474cI.c();
        }
        t(null);
    }

    public final Throwable b() {
        return d();
    }

    public final File c() {
        return e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Throwable d() {
        return (Throwable) this.mError.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final File e() {
        return (File) this.mFile.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean f() {
        return ((Boolean) this.mIsZoomEnable.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float g() {
        return ((Number) this.mScale.getValue()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long h() {
        return ((e) this.offset.getValue()).getPackedValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C2474c i() {
        return (C2474c) this.pdfRender.getValue();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final AbstractC2479h getResource() {
        return this.resource;
    }

    public final float k() {
        return g();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsAccessibleEnable() {
        return this.isAccessibleEnable;
    }

    public final boolean m() {
        return e() != null;
    }

    public final boolean n() {
        return f();
    }

    public final void o(Throwable th2) {
        this.mError.setValue(th2);
    }

    public final void p(File file) {
        this.mFile.setValue(file);
    }

    public final void q(int i11) {
        this.mLoadPercent.setValue(Integer.valueOf(i11));
    }

    public final void r(float f11) {
        this.mScale.setValue(Float.valueOf(f11));
    }

    public final void s(long j11) {
        this.offset.setValue(e.d(j11));
    }

    public final void t(C2474c c2474c) {
        this.pdfRender.setValue(c2474c);
    }
}
