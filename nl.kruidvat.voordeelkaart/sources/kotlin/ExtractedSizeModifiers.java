package kotlin;

import com.adyen.threeds2.R;
import d8.t;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: f8.b0, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: NormalizeCompositionTree.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lf8/b0;", "", "Ld8/t;", "sizeModifiers", "nonSizeModifiers", "<init>", "(Ld8/t;Ld8/t;)V", "a", "()Ld8/t;", "b", "c", "(Ld8/t;Ld8/t;)Lf8/b0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ld8/t;", "f", "e", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final /* data */ class ExtractedSizeModifiers {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final t sizeModifiers;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final t nonSizeModifiers;

    /* JADX WARN: Multi-variable type inference failed */
    public ExtractedSizeModifiers() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ExtractedSizeModifiers d(ExtractedSizeModifiers extractedSizeModifiers, t tVar, t tVar2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            tVar = extractedSizeModifiers.sizeModifiers;
        }
        if ((i11 & 2) != 0) {
            tVar2 = extractedSizeModifiers.nonSizeModifiers;
        }
        return extractedSizeModifiers.c(tVar, tVar2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final t getSizeModifiers() {
        return this.sizeModifiers;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final t getNonSizeModifiers() {
        return this.nonSizeModifiers;
    }

    public final ExtractedSizeModifiers c(t sizeModifiers, t nonSizeModifiers) {
        return new ExtractedSizeModifiers(sizeModifiers, nonSizeModifiers);
    }

    public final t e() {
        return this.nonSizeModifiers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtractedSizeModifiers)) {
            return false;
        }
        ExtractedSizeModifiers extractedSizeModifiers = (ExtractedSizeModifiers) other;
        return s.e(this.sizeModifiers, extractedSizeModifiers.sizeModifiers) && s.e(this.nonSizeModifiers, extractedSizeModifiers.nonSizeModifiers);
    }

    public final t f() {
        return this.sizeModifiers;
    }

    public int hashCode() {
        return (this.sizeModifiers.hashCode() * 31) + this.nonSizeModifiers.hashCode();
    }

    public String toString() {
        return "ExtractedSizeModifiers(sizeModifiers=" + this.sizeModifiers + ", nonSizeModifiers=" + this.nonSizeModifiers + ')';
    }

    public ExtractedSizeModifiers(t tVar, t tVar2) {
        this.sizeModifiers = tVar;
        this.nonSizeModifiers = tVar2;
    }

    public /* synthetic */ ExtractedSizeModifiers(t tVar, t tVar2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? t.INSTANCE : tVar, (i11 & 2) != 0 ? t.INSTANCE : tVar2);
    }
}
