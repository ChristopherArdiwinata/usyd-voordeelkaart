package a00;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l6.i;
import v4.r1;

/* JADX INFO: renamed from: a00.a, reason: from toString */
/* JADX INFO: compiled from: KVAccessibility.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0014\u0010\u001e¨\u0006\u001f"}, d2 = {"La00/a;", "", "", "id", "Lv4/r1;", "tint", "Ll6/i;", "size", "contentDescription", "<init>", "(ILv4/r1;Ll6/i;Ljava/lang/Integer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Lv4/r1;", "d", "()Lv4/r1;", "c", "Ll6/i;", "()Ll6/i;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "kv_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfKVAccessibleIconParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final r1 tint;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final i size;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer contentDescription;

    public /* synthetic */ GandalfKVAccessibleIconParams(int i11, r1 r1Var, i iVar, Integer num, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, r1Var, iVar, num);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getContentDescription() {
        return this.contentDescription;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final i getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final r1 getTint() {
        return this.tint;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfKVAccessibleIconParams)) {
            return false;
        }
        GandalfKVAccessibleIconParams gandalfKVAccessibleIconParams = (GandalfKVAccessibleIconParams) other;
        return this.id == gandalfKVAccessibleIconParams.id && s.e(this.tint, gandalfKVAccessibleIconParams.tint) && s.e(this.size, gandalfKVAccessibleIconParams.size) && s.e(this.contentDescription, gandalfKVAccessibleIconParams.contentDescription);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        r1 r1Var = this.tint;
        int iV = (iHashCode + (r1Var == null ? 0 : r1.v(r1Var.getValue()))) * 31;
        i iVar = this.size;
        int iM = (iV + (iVar == null ? 0 : i.m(iVar.getValue()))) * 31;
        Integer num = this.contentDescription;
        return iM + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "GandalfKVAccessibleIconParams(id=" + this.id + ", tint=" + this.tint + ", size=" + this.size + ", contentDescription=" + this.contentDescription + ')';
    }

    private GandalfKVAccessibleIconParams(int i11, r1 r1Var, i iVar, Integer num) {
        this.id = i11;
        this.tint = r1Var;
        this.size = iVar;
        this.contentDescription = num;
    }

    public /* synthetic */ GandalfKVAccessibleIconParams(int i11, r1 r1Var, i iVar, Integer num, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i12 & 2) != 0 ? null : r1Var, (i12 & 4) != 0 ? null : iVar, (i12 & 8) != 0 ? null : num, null);
    }
}
