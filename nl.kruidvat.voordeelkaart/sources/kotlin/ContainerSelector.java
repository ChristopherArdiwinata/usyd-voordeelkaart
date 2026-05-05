package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import m8.Alignment;

/* JADX INFO: renamed from: f8.n, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: LayoutSelection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u001f\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\t\u001a\u0004\u0018\u00010\b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, d2 = {"Lf8/n;", "", "Lf8/r0;", "type", "", "numChildren", "Lm8/a$b;", "horizontalAlignment", "Lm8/a$c;", "verticalAlignment", "<init>", "(Lf8/r0;ILm8/a$b;Lm8/a$c;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lf8/r0;", "getType", "()Lf8/r0;", "b", "I", "getNumChildren", "c", "Lm8/a$b;", "getHorizontalAlignment-Y9TK7ig", "()Lm8/a$b;", "d", "Lm8/a$c;", "getVerticalAlignment-TcxAxEM", "()Lm8/a$c;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ContainerSelector {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final EnumC1951r0 type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int numChildren;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Alignment.b horizontalAlignment;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Alignment.c verticalAlignment;

    public /* synthetic */ ContainerSelector(EnumC1951r0 enumC1951r0, int i11, Alignment.b bVar, Alignment.c cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC1951r0, i11, bVar, cVar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerSelector)) {
            return false;
        }
        ContainerSelector containerSelector = (ContainerSelector) other;
        return this.type == containerSelector.type && this.numChildren == containerSelector.numChildren && s.e(this.horizontalAlignment, containerSelector.horizontalAlignment) && s.e(this.verticalAlignment, containerSelector.verticalAlignment);
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + Integer.hashCode(this.numChildren)) * 31;
        Alignment.b bVar = this.horizontalAlignment;
        int iH = (iHashCode + (bVar == null ? 0 : Alignment.b.h(bVar.getValue()))) * 31;
        Alignment.c cVar = this.verticalAlignment;
        return iH + (cVar != null ? Alignment.c.h(cVar.getValue()) : 0);
    }

    public String toString() {
        return "ContainerSelector(type=" + this.type + ", numChildren=" + this.numChildren + ", horizontalAlignment=" + this.horizontalAlignment + ", verticalAlignment=" + this.verticalAlignment + ')';
    }

    private ContainerSelector(EnumC1951r0 enumC1951r0, int i11, Alignment.b bVar, Alignment.c cVar) {
        this.type = enumC1951r0;
        this.numChildren = i11;
        this.horizontalAlignment = bVar;
        this.verticalAlignment = cVar;
    }

    public /* synthetic */ ContainerSelector(EnumC1951r0 enumC1951r0, int i11, Alignment.b bVar, Alignment.c cVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC1951r0, i11, (i12 & 4) != 0 ? null : bVar, (i12 & 8) != 0 ? null : cVar, null);
    }
}
