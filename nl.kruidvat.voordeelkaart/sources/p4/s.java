package p4;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: Autofill.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u000bJ\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR$\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R%\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001e"}, d2 = {"Lp4/s;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "Lp4/u;", "a", "Ljava/util/List;", "()Ljava/util/List;", "autofillTypes", "Lu4/g;", "b", "Lu4/g;", "()Lu4/g;", "setBoundingBox", "(Lu4/g;)V", "boundingBox", "Lkotlin/Function1;", "", "Ll30/j0;", "c", "Lz30/l;", "()Lz30/l;", "onFill", "d", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@l30.e
public final class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f60857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f60858f;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<u> autofillTypes;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private u4.g boundingBox;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final z30.l<String, j0> onFill;

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        f60857e = 8;
        f60858f = companion;
    }

    public final List<u> a() {
        return this.autofillTypes;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final u4.g getBoundingBox() {
        return this.boundingBox;
    }

    public final z30.l<String, j0> c() {
        return this.onFill;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof s)) {
            return false;
        }
        s sVar = (s) other;
        return kotlin.jvm.internal.s.e(this.autofillTypes, sVar.autofillTypes) && kotlin.jvm.internal.s.e(this.boundingBox, sVar.boundingBox) && this.onFill == sVar.onFill;
    }

    public int hashCode() {
        int iHashCode = this.autofillTypes.hashCode() * 31;
        u4.g gVar = this.boundingBox;
        int iHashCode2 = (iHashCode + (gVar != null ? gVar.hashCode() : 0)) * 31;
        z30.l<String, j0> lVar = this.onFill;
        return iHashCode2 + (lVar != null ? lVar.hashCode() : 0);
    }
}
