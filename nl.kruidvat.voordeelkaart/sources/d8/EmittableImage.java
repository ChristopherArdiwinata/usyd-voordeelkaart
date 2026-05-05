package d8;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: d8.n, reason: from toString */
/* JADX INFO: compiled from: Image.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0004\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001a\u001a\u0004\b\n\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010$\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\f\u0010 \u001a\u0004\b\u0012\u0010!\"\u0004\b\"\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006%"}, d2 = {"Ld8/n;", "Ld8/k;", "<init>", "()V", "copy", "()Ld8/k;", "", "toString", "()Ljava/lang/String;", "Ld8/t;", "a", "Ld8/t;", "d", "()Ld8/t;", "e", "(Ld8/t;)V", "modifier", "Ld8/x;", "b", "Ld8/x;", "c", "()Ld8/x;", "h", "(Ld8/x;)V", "provider", "Ld8/h;", "Ld8/h;", "()Ld8/h;", "f", "(Ld8/h;)V", "colorFilterParams", "Lm8/e;", "I", "()I", "g", "(I)V", "contentScale", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EmittableImage implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private x provider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private h colorFilterParams;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private t modifier = t.INSTANCE;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private int contentScale = m8.e.INSTANCE.c();

    /* JADX INFO: renamed from: a, reason: from getter */
    public final h getColorFilterParams() {
        return this.colorFilterParams;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getContentScale() {
        return this.contentScale;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final x getProvider() {
        return this.provider;
    }

    @Override // d8.k
    public k copy() {
        EmittableImage emittableImage = new EmittableImage();
        emittableImage.e(getModifier());
        emittableImage.provider = this.provider;
        emittableImage.colorFilterParams = this.colorFilterParams;
        emittableImage.contentScale = this.contentScale;
        return emittableImage;
    }

    @Override // d8.k
    /* JADX INFO: renamed from: d, reason: from getter */
    public t getModifier() {
        return this.modifier;
    }

    @Override // d8.k
    public void e(t tVar) {
        this.modifier = tVar;
    }

    public final void f(h hVar) {
        this.colorFilterParams = hVar;
    }

    public final void g(int i11) {
        this.contentScale = i11;
    }

    public final void h(x xVar) {
        this.provider = xVar;
    }

    public String toString() {
        return "EmittableImage(modifier=" + getModifier() + ", provider=" + this.provider + ", colorFilterParams=" + this.colorFilterParams + ", contentScale=" + ((Object) m8.e.i(this.contentScale)) + ')';
    }
}
