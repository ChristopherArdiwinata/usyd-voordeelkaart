package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m8.Alignment;

/* JADX INFO: renamed from: f8.i, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: LayoutSelection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u001d\u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, d2 = {"Lf8/i;", "", "Lf8/r0;", "type", "Lm8/a$b;", "horizontalAlignment", "Lm8/a$c;", "verticalAlignment", "<init>", "(Lf8/r0;IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lf8/r0;", "getType", "()Lf8/r0;", "b", "I", "getHorizontalAlignment-PGIyAqw", "c", "getVerticalAlignment-mnfRV0w", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class BoxChildSelector {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final EnumC1951r0 type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int horizontalAlignment;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int verticalAlignment;

    public /* synthetic */ BoxChildSelector(EnumC1951r0 enumC1951r0, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC1951r0, i11, i12);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoxChildSelector)) {
            return false;
        }
        BoxChildSelector boxChildSelector = (BoxChildSelector) other;
        return this.type == boxChildSelector.type && Alignment.b.g(this.horizontalAlignment, boxChildSelector.horizontalAlignment) && Alignment.c.g(this.verticalAlignment, boxChildSelector.verticalAlignment);
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + Alignment.b.h(this.horizontalAlignment)) * 31) + Alignment.c.h(this.verticalAlignment);
    }

    public String toString() {
        return "BoxChildSelector(type=" + this.type + ", horizontalAlignment=" + ((Object) Alignment.b.i(this.horizontalAlignment)) + ", verticalAlignment=" + ((Object) Alignment.c.i(this.verticalAlignment)) + ')';
    }

    private BoxChildSelector(EnumC1951r0 enumC1951r0, int i11, int i12) {
        this.type = enumC1951r0;
        this.horizontalAlignment = i11;
        this.verticalAlignment = i12;
    }
}
