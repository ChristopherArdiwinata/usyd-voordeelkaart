package y50;

import java.util.Arrays;
import k60.e1;
import p40.h0;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends r<Character> {
    public e(char c11) {
        super(Character.valueOf(c11));
    }

    private final String c(char c11) {
        switch (c11) {
            case '\b':
                return "\\b";
            case '\t':
                return "\\t";
            case '\n':
                return "\\n";
            case 11:
            default:
                return e(c11) ? String.valueOf(c11) : "?";
            case '\f':
                return "\\f";
            case '\r':
                return "\\r";
        }
    }

    private final boolean e(char c11) {
        byte type = (byte) Character.getType(c11);
        return (type == 0 || type == 13 || type == 14 || type == 15 || type == 16 || type == 18 || type == 19) ? false : true;
    }

    @Override // y50.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e1 a(h0 module) {
        kotlin.jvm.internal.s.i(module, "module");
        e1 e1VarV = module.f().v();
        kotlin.jvm.internal.s.h(e1VarV, "getCharType(...)");
        return e1VarV;
    }

    @Override // y50.g
    public String toString() {
        String str = String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{Integer.valueOf(b().charValue()), c(b().charValue())}, 2));
        kotlin.jvm.internal.s.h(str, "format(...)");
        return str;
    }
}
