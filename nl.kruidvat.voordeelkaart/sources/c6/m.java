package c6;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import x5.a4;
import x5.z3;

/* JADX INFO: compiled from: EditProcessor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\b*\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0017R$\u0010 \u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u001c8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lc6/m;", "", "<init>", "()V", "", "Lc6/j;", "editCommands", "failedCommand", "", "c", "(Ljava/util/List;Lc6/j;)Ljava/lang/String;", "f", "(Lc6/j;)Ljava/lang/String;", "Lc6/t0;", "value", "Lc6/b1;", "textInputSession", "Ll30/j0;", "e", "(Lc6/t0;Lc6/b1;)V", "b", "(Ljava/util/List;)Lc6/t0;", "g", "()Lc6/t0;", "a", "Lc6/t0;", "getMBufferState$ui_text", "mBufferState", "Lc6/n;", "Lc6/n;", "getMBuffer$ui_text", "()Lc6/n;", "mBuffer", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TextFieldValue mBufferState = new TextFieldValue(x5.g.f(), z3.INSTANCE.a(), (z3) null, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private n mBuffer = new n(this.mBufferState.getText(), this.mBufferState.getSelection(), null);

    private final String c(List<? extends j> editCommands, final j failedCommand) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error while applying EditCommand batch to buffer (length=" + this.mBuffer.h() + ", composition=" + this.mBuffer.d() + ", selection=" + ((Object) z3.q(this.mBuffer.i())) + "):");
        kotlin.jvm.internal.s.h(sb2, "append(...)");
        sb2.append('\n');
        kotlin.jvm.internal.s.h(sb2, "append(...)");
        kotlin.collections.g0.z0(editCommands, sb2, (R.styleable.AppCompatTheme_windowMinWidthMajor & 2) != 0 ? ", " : "\n", (R.styleable.AppCompatTheme_windowMinWidthMajor & 4) != 0 ? "" : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 8) == 0 ? null : "", (R.styleable.AppCompatTheme_windowMinWidthMajor & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowMinWidthMajor & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 64) != 0 ? null : new z30.l() { // from class: c6.l
            @Override // z30.l
            public final Object invoke(Object obj) {
                return m.d(failedCommand, this, (j) obj);
            }
        });
        String string = sb2.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(j jVar, m mVar, j jVar2) {
        return (jVar == jVar2 ? " > " : "   ") + mVar.f(jVar2);
    }

    private final String f(j jVar) {
        if (jVar instanceof CommitTextCommand) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("CommitTextCommand(text.length=");
            CommitTextCommand commitTextCommand = (CommitTextCommand) jVar;
            sb2.append(commitTextCommand.c().length());
            sb2.append(", newCursorPosition=");
            sb2.append(commitTextCommand.getNewCursorPosition());
            sb2.append(')');
            return sb2.toString();
        }
        if (jVar instanceof SetComposingTextCommand) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("SetComposingTextCommand(text.length=");
            SetComposingTextCommand setComposingTextCommand = (SetComposingTextCommand) jVar;
            sb3.append(setComposingTextCommand.c().length());
            sb3.append(", newCursorPosition=");
            sb3.append(setComposingTextCommand.getNewCursorPosition());
            sb3.append(')');
            return sb3.toString();
        }
        if (jVar instanceof SetComposingRegionCommand) {
            return ((SetComposingRegionCommand) jVar).toString();
        }
        if (jVar instanceof DeleteSurroundingTextCommand) {
            return ((DeleteSurroundingTextCommand) jVar).toString();
        }
        if (jVar instanceof DeleteSurroundingTextInCodePointsCommand) {
            return ((DeleteSurroundingTextInCodePointsCommand) jVar).toString();
        }
        if (jVar instanceof SetSelectionCommand) {
            return ((SetSelectionCommand) jVar).toString();
        }
        if (jVar instanceof p) {
            return ((p) jVar).toString();
        }
        if (jVar instanceof a) {
            return ((a) jVar).toString();
        }
        if (jVar instanceof b0) {
            return ((b0) jVar).toString();
        }
        if (jVar instanceof g) {
            return ((g) jVar).toString();
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Unknown EditCommand: ");
        String strU = kotlin.jvm.internal.o0.c(jVar.getClass()).u();
        if (strU == null) {
            strU = "{anonymous EditCommand}";
        }
        sb4.append(strU);
        return sb4.toString();
    }

    public final TextFieldValue b(List<? extends j> editCommands) {
        j jVar;
        j jVar2 = null;
        try {
            int size = editCommands.size();
            int i11 = 0;
            j jVar3 = null;
            while (i11 < size) {
                try {
                    jVar = editCommands.get(i11);
                } catch (Exception e11) {
                    e = e11;
                    jVar2 = jVar3;
                }
                try {
                    jVar.a(this.mBuffer);
                    i11++;
                    jVar3 = jVar;
                } catch (Exception e12) {
                    e = e12;
                    jVar2 = jVar;
                    throw new RuntimeException(c(editCommands, jVar2), e);
                }
            }
            x5.e eVarS = this.mBuffer.s();
            long jI = this.mBuffer.i();
            z3 z3VarB = z3.b(jI);
            z3VarB.getPackedValue();
            z3 z3Var = z3.m(this.mBufferState.getSelection()) ? null : z3VarB;
            TextFieldValue textFieldValue = new TextFieldValue(eVarS, z3Var != null ? z3Var.getPackedValue() : a4.b(z3.k(jI), z3.l(jI)), this.mBuffer.d(), (DefaultConstructorMarker) null);
            this.mBufferState = textFieldValue;
            return textFieldValue;
        } catch (Exception e13) {
            e = e13;
        }
    }

    public final void e(TextFieldValue value, b1 textInputSession) {
        boolean zE = kotlin.jvm.internal.s.e(value.getComposition(), this.mBuffer.d());
        boolean z11 = true;
        boolean z12 = false;
        if (!kotlin.jvm.internal.s.e(this.mBufferState.getText().getText(), value.getText().getText())) {
            this.mBuffer = new n(value.getText(), value.getSelection(), null);
        } else if (z3.g(this.mBufferState.getSelection(), value.getSelection())) {
            z11 = false;
        } else {
            this.mBuffer.p(z3.l(value.getSelection()), z3.k(value.getSelection()));
            z12 = true;
            z11 = false;
        }
        if (value.getComposition() == null) {
            this.mBuffer.a();
        } else if (!z3.h(value.getComposition().getPackedValue())) {
            this.mBuffer.n(z3.l(value.getComposition().getPackedValue()), z3.k(value.getComposition().getPackedValue()));
        }
        if (z11 || (!z12 && !zE)) {
            this.mBuffer.a();
            value = TextFieldValue.h(value, null, 0L, null, 3, null);
        }
        TextFieldValue textFieldValue = this.mBufferState;
        this.mBufferState = value;
        if (textInputSession != null) {
            textInputSession.d(textFieldValue, value);
        }
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final TextFieldValue getMBufferState() {
        return this.mBufferState;
    }
}
