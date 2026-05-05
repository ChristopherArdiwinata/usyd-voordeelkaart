package m3;

import c6.CommitTextCommand;
import c6.ImeOptions;
import c6.TextFieldValue;
import c6.TransformedText;
import c6.a0;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.m2;
import kotlin.n3;
import kotlin.n4;
import kotlin.y5;
import n5.a2;
import n5.b2;
import o3.g2;
import x5.a4;
import x5.z3;

/* JADX INFO: compiled from: CoreTextFieldSemanticsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b;\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u0019*\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ]\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00103\u001a\u0004\b9\u00105\"\u0004\b:\u00107R\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00103\u001a\u0004\b\f\u00105\"\u0004\b<\u00107R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0014\u0010V\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u00105¨\u0006W"}, d2 = {"Lm3/v;", "Ln5/m;", "Ln5/a2;", "Lc6/c1;", "transformedText", "Lc6/t0;", "value", "Lc3/n3;", "state", "", "readOnly", "enabled", "isPassword", "Lc6/i0;", "offsetMapping", "Lo3/g2;", "manager", "Lc6/u;", "imeOptions", "Lt4/d0;", "focusRequester", "<init>", "(Lc6/c1;Lc6/t0;Lc3/n3;ZZZLc6/i0;Lo3/g2;Lc6/u;Lt4/d0;)V", "", "text", "Ll30/j0;", "E3", "(Lc3/n3;Ljava/lang/String;ZZ)V", "Lu5/i0;", "s2", "(Lu5/i0;)V", "F3", "r", "Lc6/c1;", "getTransformedText", "()Lc6/c1;", "setTransformedText", "(Lc6/c1;)V", "x", "Lc6/t0;", "getValue", "()Lc6/t0;", "setValue", "(Lc6/t0;)V", "y", "Lc3/n3;", "getState", "()Lc3/n3;", "setState", "(Lc3/n3;)V", "A", "Z", "getReadOnly", "()Z", "setReadOnly", "(Z)V", "B", "getEnabled", "setEnabled", "C", "setPassword", m20.a.f49006c, "Lc6/i0;", "getOffsetMapping", "()Lc6/i0;", "setOffsetMapping", "(Lc6/i0;)V", "E", "Lo3/g2;", "getManager", "()Lo3/g2;", "setManager", "(Lo3/g2;)V", "F", "Lc6/u;", "getImeOptions", "()Lc6/u;", "setImeOptions", "(Lc6/u;)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Lt4/d0;", "getFocusRequester", "()Lt4/d0;", "setFocusRequester", "(Lt4/d0;)V", "o2", "shouldMergeDescendantSemantics", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v extends n5.m implements a2 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean readOnly;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean isPassword;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private c6.i0 offsetMapping;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private g2 manager;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private ImeOptions imeOptions;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private t4.d0 focusRequester;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private TransformedText transformedText;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private TextFieldValue value;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private n3 state;

    public v(TransformedText transformedText, TextFieldValue textFieldValue, n3 n3Var, boolean z11, boolean z12, boolean z13, c6.i0 i0Var, g2 g2Var, ImeOptions imeOptions, t4.d0 d0Var) {
        this.transformedText = transformedText;
        this.value = textFieldValue;
        this.state = n3Var;
        this.readOnly = z11;
        this.enabled = z12;
        this.isPassword = z13;
        this.offsetMapping = i0Var;
        this.manager = g2Var;
        this.imeOptions = imeOptions;
        this.focusRequester = d0Var;
        g2Var.O0(new z30.a() { // from class: m3.m
            @Override // z30.a
            public final Object invoke() {
                return v.s3(this.f49086a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A3(v vVar) {
        vVar.state.p().invoke(c6.t.j(vVar.imeOptions.getImeAction()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B3(v vVar) {
        m2.l0(vVar.state, vVar.focusRequester, !vVar.readOnly);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C3(v vVar) {
        g2.N(vVar.manager, false, 1, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D3(v vVar) {
        g2.D(vVar.manager, false, 1, null);
        return true;
    }

    private final void E3(n3 state, String text, boolean readOnly, boolean enabled) {
        if (readOnly || !enabled) {
            return;
        }
        c6.b1 inputSession = state.getInputSession();
        if (inputSession != null) {
            n4.INSTANCE.j(kotlin.collections.u.q(new c6.g(), new CommitTextCommand(text, 1)), state.getProcessor(), state.r(), inputSession);
        } else {
            state.r().invoke(new TextFieldValue(text, a4.a(text.length()), (z3) null, 4, (DefaultConstructorMarker) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G3(v vVar) {
        n5.k.k(vVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s3(v vVar) {
        n5.k.k(vVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t3(v vVar, p4.z zVar) {
        vVar.state.O(true);
        vVar.state.I(true);
        n3 n3Var = vVar.state;
        CharSequence charSequenceA = zVar.a();
        kotlin.jvm.internal.s.g(charSequenceA, "null cannot be cast to non-null type kotlin.String");
        vVar.E3(n3Var, (String) charSequenceA, vVar.readOnly, vVar.enabled);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u3(v vVar) {
        vVar.manager.I();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v3(v vVar) {
        vVar.manager.w0();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w3(v vVar, List list) {
        if (vVar.state.n() == null) {
            return false;
        }
        y5 y5VarN = vVar.state.n();
        kotlin.jvm.internal.s.f(y5VarN);
        list.add(y5VarN.getValue());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x3(v vVar, x5.e eVar) {
        vVar.E3(vVar.state, eVar.getText(), vVar.readOnly, vVar.enabled);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y3(v vVar, u5.i0 i0Var, x5.e eVar) {
        if (vVar.readOnly || !vVar.enabled) {
            return false;
        }
        c6.b1 inputSession = vVar.state.getInputSession();
        if (inputSession != null) {
            n4.INSTANCE.j(kotlin.collections.u.q(new c6.p(), new CommitTextCommand(eVar, 1)), vVar.state.getProcessor(), vVar.state.r(), inputSession);
        } else {
            vVar.state.r().invoke(new TextFieldValue(x60.r.J0(vVar.value.l(), z3.n(vVar.value.getSelection()), z3.i(vVar.value.getSelection()), eVar).toString(), a4.a(z3.n(vVar.value.getSelection()) + eVar.length()), (z3) null, 4, (DefaultConstructorMarker) null));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z3(v vVar, int i11, int i12, boolean z11) {
        if (!z11) {
            i11 = vVar.offsetMapping.a(i11);
        }
        if (!z11) {
            i12 = vVar.offsetMapping.a(i12);
        }
        if (!vVar.enabled) {
            return false;
        }
        if (i11 == z3.n(vVar.value.getSelection()) && i12 == z3.i(vVar.value.getSelection())) {
            return false;
        }
        if (Math.min(i11, i12) < 0 || Math.max(i11, i12) > vVar.value.getText().length()) {
            vVar.manager.O();
            return false;
        }
        if (z11 || i11 == i12) {
            vVar.manager.O();
        } else {
            g2.N(vVar.manager, false, 1, null);
        }
        vVar.state.r().invoke(new TextFieldValue(vVar.value.getText(), a4.b(i11, i12), (z3) null, 4, (DefaultConstructorMarker) null));
        return true;
    }

    public final void F3(TransformedText transformedText, TextFieldValue value, n3 state, boolean readOnly, boolean enabled, boolean isPassword, c6.i0 offsetMapping, g2 manager, ImeOptions imeOptions, t4.d0 focusRequester) {
        boolean z11 = this.enabled;
        boolean z12 = false;
        boolean z13 = z11 && !this.readOnly;
        boolean z14 = this.isPassword;
        ImeOptions imeOptions2 = this.imeOptions;
        g2 g2Var = this.manager;
        if (enabled && !readOnly) {
            z12 = true;
        }
        this.transformedText = transformedText;
        this.value = value;
        this.state = state;
        this.readOnly = readOnly;
        this.enabled = enabled;
        this.offsetMapping = offsetMapping;
        this.manager = manager;
        this.imeOptions = imeOptions;
        this.focusRequester = focusRequester;
        if (enabled != z11 || z12 != z13 || !kotlin.jvm.internal.s.e(imeOptions, imeOptions2) || isPassword != z14 || !z3.h(value.getSelection())) {
            b2.b(this);
        }
        if (kotlin.jvm.internal.s.e(manager, g2Var)) {
            return;
        }
        manager.O0(new z30.a() { // from class: m3.i
            @Override // z30.a
            public final Object invoke() {
                return v.G3(this.f49062a);
            }
        });
    }

    @Override // n5.a2
    /* JADX INFO: renamed from: o2 */
    public boolean getMergeDescendants() {
        return true;
    }

    @Override // n5.a2
    public void s2(final u5.i0 i0Var) {
        u5.g0.j0(i0Var, this.value.getText());
        u5.g0.f0(i0Var, this.transformedText.getText());
        u5.g0.z0(i0Var, this.value.getSelection());
        u5.g0.a0(i0Var, p4.v.INSTANCE.a());
        p4.z zVarB = p4.a0.b(p4.z.INSTANCE, this.value.getText());
        if (zVarB != null) {
            u5.g0.g0(i0Var, zVarB);
        }
        u5.g0.z(i0Var, null, new z30.l() { // from class: m3.n
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(v.t3(this.f49087a, (p4.z) obj));
            }
        }, 1, null);
        int keyboardType = this.imeOptions.getKeyboardType();
        a0.Companion companion = c6.a0.INSTANCE;
        if (c6.a0.n(keyboardType, companion.c())) {
            u5.g0.c0(i0Var, p4.x.INSTANCE.a());
        } else if (c6.a0.n(keyboardType, companion.f()) || c6.a0.n(keyboardType, companion.e())) {
            u5.g0.c0(i0Var, p4.x.INSTANCE.b());
        } else if (c6.a0.n(keyboardType, companion.g())) {
            u5.g0.c0(i0Var, p4.x.INSTANCE.c());
        }
        if (!this.enabled) {
            u5.g0.i(i0Var);
        }
        if (this.isPassword) {
            u5.g0.M(i0Var);
        }
        boolean z11 = this.enabled && !this.readOnly;
        u5.g0.e0(i0Var, z11);
        u5.g0.q(i0Var, null, new z30.l() { // from class: m3.p
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(v.w3(this.f49090a, (List) obj));
            }
        }, 1, null);
        if (z11) {
            u5.g0.y0(i0Var, null, new z30.l() { // from class: m3.q
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(v.x3(this.f49105a, (x5.e) obj));
                }
            }, 1, null);
            u5.g0.v(i0Var, null, new z30.l() { // from class: m3.r
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(v.y3(this.f49107a, i0Var, (x5.e) obj));
                }
            }, 1, null);
        }
        u5.g0.s0(i0Var, null, new z30.q() { // from class: m3.s
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(v.z3(this.f49110a, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue()));
            }
        }, 1, null);
        u5.g0.B(i0Var, this.imeOptions.getImeAction(), null, new z30.a() { // from class: m3.t
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(v.A3(this.f49122a));
            }
        }, 2, null);
        u5.g0.x(i0Var, null, new z30.a() { // from class: m3.u
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(v.B3(this.f49123a));
            }
        }, 1, null);
        u5.g0.D(i0Var, null, new z30.a() { // from class: m3.j
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(v.C3(this.f49063a));
            }
        }, 1, null);
        if (!z3.h(this.value.getSelection()) && !this.isPassword) {
            u5.g0.e(i0Var, null, new z30.a() { // from class: m3.k
                @Override // z30.a
                public final Object invoke() {
                    return Boolean.valueOf(v.D3(this.f49081a));
                }
            }, 1, null);
            if (this.enabled && !this.readOnly) {
                u5.g0.g(i0Var, null, new z30.a() { // from class: m3.l
                    @Override // z30.a
                    public final Object invoke() {
                        return Boolean.valueOf(v.u3(this.f49083a));
                    }
                }, 1, null);
            }
        }
        if (!this.enabled || this.readOnly) {
            return;
        }
        u5.g0.O(i0Var, null, new z30.a() { // from class: m3.o
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(v.v3(this.f49088a));
            }
        }, 1, null);
    }
}
