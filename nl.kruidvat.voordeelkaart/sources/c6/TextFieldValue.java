package c6;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import x5.a4;
import x5.u2;
import x5.z3;

/* JADX INFO: renamed from: c6.t0, reason: from toString */
/* JADX INFO: compiled from: TextFieldValue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001\u0019B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB)\b\u0016\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\u000bJ-\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ+\u0010\u000e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0011\u0010\n\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b%\u0010\u0018¨\u0006'"}, d2 = {"Lc6/t0;", "", "Lx5/e;", "annotatedString", "Lx5/z3;", "selection", "composition", "<init>", "(Lx5/e;JLx5/z3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "text", "(Ljava/lang/String;JLx5/z3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "f", "(Lx5/e;JLx5/z3;)Lc6/t0;", "e", "(Ljava/lang/String;JLx5/z3;)Lc6/t0;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Lx5/e;", "i", "()Lx5/e;", "b", "J", "k", "()J", "c", "Lx5/z3;", "j", "()Lx5/z3;", "l", "d", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class TextFieldValue {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final k4.v<TextFieldValue, Object> f12418e = k4.y.e(new z30.p() { // from class: c6.r0
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return TextFieldValue.c((k4.z) obj, (TextFieldValue) obj2);
        }
    }, new z30.l() { // from class: c6.s0
        @Override // z30.l
        public final Object invoke(Object obj) {
            return TextFieldValue.d(obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final x5.e text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long selection;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final z3 composition;

    public /* synthetic */ TextFieldValue(String str, long j11, z3 z3Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j11, z3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(k4.z zVar, TextFieldValue textFieldValue) {
        return kotlin.collections.u.g(u2.T1(textFieldValue.text, u2.v1(), zVar), u2.T1(z3.b(textFieldValue.selection), u2.R1(z3.INSTANCE), zVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue d(Object obj) {
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        k4.v<x5.e, Object> vVarV1 = u2.v1();
        Boolean bool = Boolean.FALSE;
        z3 z3VarA = null;
        x5.e eVarA = ((!kotlin.jvm.internal.s.e(obj2, bool) || (vVarV1 instanceof x5.w)) && obj2 != null) ? vVarV1.a(obj2) : null;
        kotlin.jvm.internal.s.f(eVarA);
        Object obj3 = list.get(1);
        k4.v<z3, Object> vVarR1 = u2.R1(z3.INSTANCE);
        if ((!kotlin.jvm.internal.s.e(obj3, bool) || (vVarR1 instanceof x5.w)) && obj3 != null) {
            z3VarA = vVarR1.a(obj3);
        }
        kotlin.jvm.internal.s.f(z3VarA);
        return new TextFieldValue(eVarA, z3VarA.getPackedValue(), (z3) null, 4, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ TextFieldValue g(TextFieldValue textFieldValue, String str, long j11, z3 z3Var, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = textFieldValue.selection;
        }
        if ((i11 & 4) != 0) {
            z3Var = textFieldValue.composition;
        }
        return textFieldValue.e(str, j11, z3Var);
    }

    public static /* synthetic */ TextFieldValue h(TextFieldValue textFieldValue, x5.e eVar, long j11, z3 z3Var, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            eVar = textFieldValue.text;
        }
        if ((i11 & 2) != 0) {
            j11 = textFieldValue.selection;
        }
        if ((i11 & 4) != 0) {
            z3Var = textFieldValue.composition;
        }
        return textFieldValue.f(eVar, j11, z3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TextFieldValue e(String text, long selection, z3 composition) {
        return new TextFieldValue(new x5.e(text, null, 2, 0 == true ? 1 : 0), selection, composition, (DefaultConstructorMarker) null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextFieldValue)) {
            return false;
        }
        TextFieldValue textFieldValue = (TextFieldValue) other;
        return z3.g(this.selection, textFieldValue.selection) && kotlin.jvm.internal.s.e(this.composition, textFieldValue.composition) && kotlin.jvm.internal.s.e(this.text, textFieldValue.text);
    }

    public final TextFieldValue f(x5.e annotatedString, long selection, z3 composition) {
        return new TextFieldValue(annotatedString, selection, composition, (DefaultConstructorMarker) null);
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + z3.o(this.selection)) * 31;
        z3 z3Var = this.composition;
        return iHashCode + (z3Var != null ? z3.o(z3Var.getPackedValue()) : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final x5.e getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final z3 getComposition() {
        return this.composition;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getSelection() {
        return this.selection;
    }

    public final String l() {
        return this.text.getText();
    }

    public String toString() {
        return "TextFieldValue(text='" + ((Object) this.text) + "', selection=" + ((Object) z3.q(this.selection)) + ", composition=" + this.composition + ')';
    }

    public /* synthetic */ TextFieldValue(x5.e eVar, long j11, z3 z3Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, j11, z3Var);
    }

    private TextFieldValue(x5.e eVar, long j11, z3 z3Var) {
        this.text = eVar;
        this.selection = a4.c(j11, 0, l().length());
        this.composition = z3Var != null ? z3.b(a4.c(z3Var.getPackedValue(), 0, l().length())) : null;
    }

    public /* synthetic */ TextFieldValue(x5.e eVar, long j11, z3 z3Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, (i11 & 2) != 0 ? z3.INSTANCE.a() : j11, (i11 & 4) != 0 ? null : z3Var, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ TextFieldValue(String str, long j11, z3 z3Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? z3.INSTANCE.a() : j11, (i11 & 4) != 0 ? null : z3Var, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TextFieldValue(String str, long j11, z3 z3Var) {
        this(new x5.e(str, null, 2, 0 == true ? 1 : 0), j11, z3Var, (DefaultConstructorMarker) null);
    }
}
