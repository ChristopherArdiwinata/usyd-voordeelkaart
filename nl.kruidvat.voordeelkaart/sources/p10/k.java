package p10;

import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonEncodingException;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigDecimal;
import p10.i;

/* JADX INFO: compiled from: JsonUtf8Reader.java */
/* JADX INFO: loaded from: classes5.dex */
final class k extends i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final jf0.h f59273m = jf0.h.d("'\\");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final jf0.h f59274n = jf0.h.d("\"\\");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final jf0.h f59275o = jf0.h.d("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final jf0.h f59276p = jf0.h.d("\n\r");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final jf0.h f59277q = jf0.h.d("*/");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final jf0.g f59278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final jf0.e f59279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f59280i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f59281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f59282k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f59283l;

    k(jf0.g gVar) {
        if (gVar == null) {
            throw new NullPointerException("source == null");
        }
        this.f59278g = gVar;
        this.f59279h = gVar.getBufferField();
        i0(6);
    }

    private void A0() throws IOException {
        if (!this.f59269e) {
            throw v0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private int C0() throws IOException {
        int[] iArr = this.f59266b;
        int i11 = this.f59265a;
        int i12 = iArr[i11 - 1];
        if (i12 == 1) {
            iArr[i11 - 1] = 2;
        } else if (i12 == 2) {
            int iX0 = X0(true);
            this.f59279h.readByte();
            if (iX0 != 44) {
                if (iX0 != 59) {
                    if (iX0 != 93) {
                        throw v0("Unterminated array");
                    }
                    this.f59280i = 4;
                    return 4;
                }
                A0();
            }
        } else {
            if (i12 == 3 || i12 == 5) {
                iArr[i11 - 1] = 4;
                if (i12 == 5) {
                    int iX02 = X0(true);
                    this.f59279h.readByte();
                    if (iX02 != 44) {
                        if (iX02 != 59) {
                            if (iX02 != 125) {
                                throw v0("Unterminated object");
                            }
                            this.f59280i = 2;
                            return 2;
                        }
                        A0();
                    }
                }
                int iX03 = X0(true);
                if (iX03 == 34) {
                    this.f59279h.readByte();
                    this.f59280i = 13;
                    return 13;
                }
                if (iX03 == 39) {
                    this.f59279h.readByte();
                    A0();
                    this.f59280i = 12;
                    return 12;
                }
                if (iX03 != 125) {
                    A0();
                    if (!T0((char) iX03)) {
                        throw v0("Expected name");
                    }
                    this.f59280i = 14;
                    return 14;
                }
                if (i12 == 5) {
                    throw v0("Expected name");
                }
                this.f59279h.readByte();
                this.f59280i = 2;
                return 2;
            }
            if (i12 == 4) {
                iArr[i11 - 1] = 5;
                int iX04 = X0(true);
                this.f59279h.readByte();
                if (iX04 != 58) {
                    if (iX04 != 61) {
                        throw v0("Expected ':'");
                    }
                    A0();
                    if (this.f59278g.request(1L) && this.f59279h.E(0L) == 62) {
                        this.f59279h.readByte();
                    }
                }
            } else if (i12 == 6) {
                iArr[i11 - 1] = 7;
            } else if (i12 == 7) {
                if (X0(false) == -1) {
                    this.f59280i = 18;
                    return 18;
                }
                A0();
            } else {
                if (i12 == 9) {
                    throw null;
                }
                if (i12 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
            }
        }
        int iX05 = X0(true);
        if (iX05 == 34) {
            this.f59279h.readByte();
            this.f59280i = 9;
            return 9;
        }
        if (iX05 == 39) {
            A0();
            this.f59279h.readByte();
            this.f59280i = 8;
            return 8;
        }
        if (iX05 != 44 && iX05 != 59) {
            if (iX05 == 91) {
                this.f59279h.readByte();
                this.f59280i = 3;
                return 3;
            }
            if (iX05 != 93) {
                if (iX05 == 123) {
                    this.f59279h.readByte();
                    this.f59280i = 1;
                    return 1;
                }
                int iD1 = d1();
                if (iD1 != 0) {
                    return iD1;
                }
                int iR1 = R1();
                if (iR1 != 0) {
                    return iR1;
                }
                if (!T0(this.f59279h.E(0L))) {
                    throw v0("Expected value");
                }
                A0();
                this.f59280i = 10;
                return 10;
            }
            if (i12 == 1) {
                this.f59279h.readByte();
                this.f59280i = 4;
                return 4;
            }
        }
        if (i12 != 1 && i12 != 2) {
            throw v0("Unexpected value");
        }
        A0();
        this.f59280i = 7;
        return 7;
    }

    private int D0(String str, i.a aVar) {
        int length = aVar.f59271a.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(aVar.f59271a[i11])) {
                this.f59280i = 0;
                this.f59267c[this.f59265a - 1] = str;
                return i11;
            }
        }
        return -1;
    }

    private int P0(String str, i.a aVar) {
        int length = aVar.f59271a.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(aVar.f59271a[i11])) {
                this.f59280i = 0;
                int[] iArr = this.f59268d;
                int i12 = this.f59265a - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0089, code lost:
    
        if (T0(r1) != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
    
        if (r6 != 2) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        if (r7 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0093, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0095, code lost:
    
        if (r10 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0099, code lost:
    
        if (r8 != r16) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009b, code lost:
    
        if (r10 != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009d, code lost:
    
        if (r10 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a0, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a1, code lost:
    
        r19.f59281j = r8;
        r19.f59279h.skip(r5);
        r19.f59280i = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ad, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ae, code lost:
    
        if (r6 == 2) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b0, code lost:
    
        if (r6 == 4) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b3, code lost:
    
        if (r6 != 7) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b6, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b7, code lost:
    
        r19.f59282k = r5;
        r19.f59280i = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bd, code lost:
    
        return 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00be, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int R1() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p10.k.R1():int");
    }

    private char S1() throws IOException {
        int i11;
        if (!this.f59278g.request(1L)) {
            throw v0("Unterminated escape sequence");
        }
        byte b11 = this.f59279h.readByte();
        if (b11 == 10 || b11 == 34 || b11 == 39 || b11 == 47 || b11 == 92) {
            return (char) b11;
        }
        if (b11 == 98) {
            return '\b';
        }
        if (b11 == 102) {
            return '\f';
        }
        if (b11 == 110) {
            return '\n';
        }
        if (b11 == 114) {
            return '\r';
        }
        if (b11 == 116) {
            return '\t';
        }
        if (b11 != 117) {
            if (this.f59269e) {
                return (char) b11;
            }
            throw v0("Invalid escape sequence: \\" + ((char) b11));
        }
        if (!this.f59278g.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            byte bE = this.f59279h.E(i12);
            char c12 = (char) (c11 << 4);
            if (bE >= 48 && bE <= 57) {
                i11 = bE - 48;
            } else if (bE >= 97 && bE <= 102) {
                i11 = bE - 87;
            } else {
                if (bE < 65 || bE > 70) {
                    throw v0("\\u" + this.f59279h.N0(4L));
                }
                i11 = bE - 55;
            }
            c11 = (char) (c12 + i11);
        }
        this.f59279h.skip(4L);
        return c11;
    }

    private boolean T0(int i11) throws IOException {
        if (i11 == 9 || i11 == 10 || i11 == 12 || i11 == 13 || i11 == 32) {
            return false;
        }
        if (i11 != 35) {
            if (i11 == 44) {
                return false;
            }
            if (i11 != 47 && i11 != 61) {
                if (i11 == 123 || i11 == 125 || i11 == 58) {
                    return false;
                }
                if (i11 != 59) {
                    switch (i11) {
                        case R.styleable.AppCompatTheme_radioButtonStyle /* 91 */:
                        case R.styleable.AppCompatTheme_ratingBarStyleIndicator /* 93 */:
                            return false;
                        case R.styleable.AppCompatTheme_ratingBarStyle /* 92 */:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        A0();
        return false;
    }

    private void T1(jf0.h hVar) throws IOException {
        while (true) {
            long jU0 = this.f59278g.u0(hVar);
            if (jU0 == -1) {
                throw v0("Unterminated string");
            }
            if (this.f59279h.E(jU0) != 92) {
                this.f59279h.skip(jU0 + 1);
                return;
            } else {
                this.f59279h.skip(jU0 + 1);
                S1();
            }
        }
    }

    private boolean U1() throws IOException {
        jf0.g gVar = this.f59278g;
        jf0.h hVar = f59277q;
        long jW = gVar.W(hVar);
        boolean z11 = jW != -1;
        jf0.e eVar = this.f59279h;
        eVar.skip(z11 ? jW + ((long) hVar.F()) : eVar.getSize());
        return z11;
    }

    private void V1() throws IOException {
        long jU0 = this.f59278g.u0(f59276p);
        jf0.e eVar = this.f59279h;
        eVar.skip(jU0 != -1 ? jU0 + 1 : eVar.getSize());
    }

    private void W1() throws IOException {
        long jU0 = this.f59278g.u0(f59275o);
        jf0.e eVar = this.f59279h;
        if (jU0 == -1) {
            jU0 = eVar.getSize();
        }
        eVar.skip(jU0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        r6.f59279h.skip(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r2 != 47) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r6.f59278g.request(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        A0();
        r3 = r6.f59279h.E(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r3 == 42) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r3 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r6.f59279h.readByte();
        r6.f59279h.readByte();
        V1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r6.f59279h.readByte();
        r6.f59279h.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (U1() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        throw v0("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        if (r2 != 35) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        A0();
        V1();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int X0(boolean r7) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
        L1:
            r1 = r0
        L2:
            jf0.g r2 = r6.f59278g
            int r3 = r1 + 1
            long r4 = (long) r3
            boolean r2 = r2.request(r4)
            if (r2 == 0) goto L80
            jf0.e r2 = r6.f59279h
            long r4 = (long) r1
            byte r2 = r2.E(r4)
            r4 = 10
            if (r2 == r4) goto L7e
            r4 = 32
            if (r2 == r4) goto L7e
            r4 = 13
            if (r2 == r4) goto L7e
            r4 = 9
            if (r2 != r4) goto L25
            goto L7e
        L25:
            jf0.e r3 = r6.f59279h
            long r4 = (long) r1
            r3.skip(r4)
            r1 = 47
            if (r2 != r1) goto L72
            jf0.g r3 = r6.f59278g
            r4 = 2
            boolean r3 = r3.request(r4)
            if (r3 != 0) goto L3a
            goto L7d
        L3a:
            r6.A0()
            jf0.e r3 = r6.f59279h
            r4 = 1
            byte r3 = r3.E(r4)
            r4 = 42
            if (r3 == r4) goto L5a
            if (r3 == r1) goto L4c
            goto L7d
        L4c:
            jf0.e r1 = r6.f59279h
            r1.readByte()
            jf0.e r1 = r6.f59279h
            r1.readByte()
            r6.V1()
            goto L1
        L5a:
            jf0.e r1 = r6.f59279h
            r1.readByte()
            jf0.e r1 = r6.f59279h
            r1.readByte()
            boolean r1 = r6.U1()
            if (r1 == 0) goto L6b
            goto L1
        L6b:
            java.lang.String r7 = "Unterminated comment"
            com.squareup.moshi.JsonEncodingException r7 = r6.v0(r7)
            throw r7
        L72:
            r1 = 35
            if (r2 != r1) goto L7d
            r6.A0()
            r6.V1()
            goto L1
        L7d:
            return r2
        L7e:
            r1 = r3
            goto L2
        L80:
            if (r7 != 0) goto L84
            r7 = -1
            return r7
        L84:
            java.io.EOFException r7 = new java.io.EOFException
            java.lang.String r0 = "End of input"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p10.k.X0(boolean):int");
    }

    private String b1(jf0.h hVar) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jU0 = this.f59278g.u0(hVar);
            if (jU0 == -1) {
                throw v0("Unterminated string");
            }
            if (this.f59279h.E(jU0) != 92) {
                if (sb2 == null) {
                    String strN0 = this.f59279h.N0(jU0);
                    this.f59279h.readByte();
                    return strN0;
                }
                sb2.append(this.f59279h.N0(jU0));
                this.f59279h.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.f59279h.N0(jU0));
            this.f59279h.readByte();
            sb2.append(S1());
        }
    }

    private String c1() throws IOException {
        long jU0 = this.f59278g.u0(f59275o);
        return jU0 != -1 ? this.f59279h.N0(jU0) : this.f59279h.c1();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private int d1() throws IOException {
        String str;
        String str2;
        int i11;
        byte bE = this.f59279h.E(0L);
        if (bE == 116 || bE == 84) {
            str = "true";
            str2 = "TRUE";
            i11 = 5;
        } else if (bE == 102 || bE == 70) {
            str = "false";
            str2 = "FALSE";
            i11 = 6;
        } else {
            if (bE != 110 && bE != 78) {
                return 0;
            }
            str = Address.ADDRESS_NULL_PLACEHOLDER;
            str2 = "NULL";
            i11 = 7;
        }
        int length = str.length();
        int i12 = 1;
        while (i12 < length) {
            int i13 = i12 + 1;
            if (!this.f59278g.request(i13)) {
                return 0;
            }
            byte bE2 = this.f59279h.E(i12);
            if (bE2 != str.charAt(i12) && bE2 != str2.charAt(i12)) {
                return 0;
            }
            i12 = i13;
        }
        if (this.f59278g.request(length + 1) && T0(this.f59279h.E(length))) {
            return 0;
        }
        this.f59279h.skip(length);
        this.f59280i = i11;
        return i11;
    }

    @Override // p10.i
    public double A() throws IOException {
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        if (iC0 == 16) {
            this.f59280i = 0;
            int[] iArr = this.f59268d;
            int i11 = this.f59265a - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f59281j;
        }
        if (iC0 == 17) {
            this.f59283l = this.f59279h.N0(this.f59282k);
        } else if (iC0 == 9) {
            this.f59283l = b1(f59274n);
        } else if (iC0 == 8) {
            this.f59283l = b1(f59273m);
        } else if (iC0 == 10) {
            this.f59283l = c1();
        } else if (iC0 != 11) {
            throw new JsonDataException("Expected a double but was " + d0() + " at path " + getPath());
        }
        this.f59280i = 11;
        try {
            double d11 = Double.parseDouble(this.f59283l);
            if (this.f59269e || !(Double.isNaN(d11) || Double.isInfinite(d11))) {
                this.f59283l = null;
                this.f59280i = 0;
                int[] iArr2 = this.f59268d;
                int i12 = this.f59265a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return d11;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d11 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f59283l + " at path " + getPath());
        }
    }

    @Override // p10.i
    public int E() throws IOException {
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        if (iC0 == 16) {
            long j11 = this.f59281j;
            int i11 = (int) j11;
            if (j11 == i11) {
                this.f59280i = 0;
                int[] iArr = this.f59268d;
                int i12 = this.f59265a - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new JsonDataException("Expected an int but was " + this.f59281j + " at path " + getPath());
        }
        if (iC0 == 17) {
            this.f59283l = this.f59279h.N0(this.f59282k);
        } else if (iC0 == 9 || iC0 == 8) {
            String strB1 = iC0 == 9 ? b1(f59274n) : b1(f59273m);
            this.f59283l = strB1;
            try {
                int i13 = Integer.parseInt(strB1);
                this.f59280i = 0;
                int[] iArr2 = this.f59268d;
                int i14 = this.f59265a - 1;
                iArr2[i14] = iArr2[i14] + 1;
                return i13;
            } catch (NumberFormatException unused) {
            }
        } else if (iC0 != 11) {
            throw new JsonDataException("Expected an int but was " + d0() + " at path " + getPath());
        }
        this.f59280i = 11;
        try {
            double d11 = Double.parseDouble(this.f59283l);
            int i15 = (int) d11;
            if (i15 == d11) {
                this.f59283l = null;
                this.f59280i = 0;
                int[] iArr3 = this.f59268d;
                int i16 = this.f59265a - 1;
                iArr3[i16] = iArr3[i16] + 1;
                return i15;
            }
            throw new JsonDataException("Expected an int but was " + this.f59283l + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f59283l + " at path " + getPath());
        }
    }

    @Override // p10.i
    public long I() throws IOException {
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        if (iC0 == 16) {
            this.f59280i = 0;
            int[] iArr = this.f59268d;
            int i11 = this.f59265a - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f59281j;
        }
        if (iC0 == 17) {
            this.f59283l = this.f59279h.N0(this.f59282k);
        } else if (iC0 == 9 || iC0 == 8) {
            String strB1 = iC0 == 9 ? b1(f59274n) : b1(f59273m);
            this.f59283l = strB1;
            try {
                long j11 = Long.parseLong(strB1);
                this.f59280i = 0;
                int[] iArr2 = this.f59268d;
                int i12 = this.f59265a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return j11;
            } catch (NumberFormatException unused) {
            }
        } else if (iC0 != 11) {
            throw new JsonDataException("Expected a long but was " + d0() + " at path " + getPath());
        }
        this.f59280i = 11;
        try {
            long jLongValueExact = new BigDecimal(this.f59283l).longValueExact();
            this.f59283l = null;
            this.f59280i = 0;
            int[] iArr3 = this.f59268d;
            int i13 = this.f59265a - 1;
            iArr3[i13] = iArr3[i13] + 1;
            return jLongValueExact;
        } catch (ArithmeticException | NumberFormatException unused2) {
            throw new JsonDataException("Expected a long but was " + this.f59283l + " at path " + getPath());
        }
    }

    @Override // p10.i
    public <T> T S() throws IOException {
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        if (iC0 == 7) {
            this.f59280i = 0;
            int[] iArr = this.f59268d;
            int i11 = this.f59265a - 1;
            iArr[i11] = iArr[i11] + 1;
            return null;
        }
        throw new JsonDataException("Expected null but was " + d0() + " at path " + getPath());
    }

    public String W0() throws IOException {
        String strB1;
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        if (iC0 == 14) {
            strB1 = c1();
        } else if (iC0 == 13) {
            strB1 = b1(f59274n);
        } else if (iC0 == 12) {
            strB1 = b1(f59273m);
        } else {
            if (iC0 != 15) {
                throw new JsonDataException("Expected a name but was " + d0() + " at path " + getPath());
            }
            strB1 = this.f59283l;
            this.f59283l = null;
        }
        this.f59280i = 0;
        this.f59267c[this.f59265a - 1] = strB1;
        return strB1;
    }

    @Override // p10.i
    public String a0() throws IOException {
        String strN0;
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        if (iC0 == 10) {
            strN0 = c1();
        } else if (iC0 == 9) {
            strN0 = b1(f59274n);
        } else if (iC0 == 8) {
            strN0 = b1(f59273m);
        } else if (iC0 == 11) {
            strN0 = this.f59283l;
            this.f59283l = null;
        } else if (iC0 == 16) {
            strN0 = Long.toString(this.f59281j);
        } else {
            if (iC0 != 17) {
                throw new JsonDataException("Expected a string but was " + d0() + " at path " + getPath());
            }
            strN0 = this.f59279h.N0(this.f59282k);
        }
        this.f59280i = 0;
        int[] iArr = this.f59268d;
        int i11 = this.f59265a - 1;
        iArr[i11] = iArr[i11] + 1;
        return strN0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f59280i = 0;
        this.f59266b[0] = 8;
        this.f59265a = 1;
        this.f59279h.e();
        this.f59278g.close();
    }

    @Override // p10.i
    public i.b d0() throws IOException {
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        switch (iC0) {
            case 1:
                return i.b.BEGIN_OBJECT;
            case 2:
                return i.b.END_OBJECT;
            case 3:
                return i.b.BEGIN_ARRAY;
            case 4:
                return i.b.END_ARRAY;
            case 5:
            case 6:
                return i.b.BOOLEAN;
            case 7:
                return i.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return i.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return i.b.NAME;
            case 16:
            case 17:
                return i.b.NUMBER;
            case 18:
                return i.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // p10.i
    public void e() throws IOException {
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        if (iC0 == 3) {
            i0(1);
            this.f59268d[this.f59265a - 1] = 0;
            this.f59280i = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + d0() + " at path " + getPath());
        }
    }

    @Override // p10.i
    public void f() throws IOException {
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        if (iC0 == 1) {
            i0(3);
            this.f59280i = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + d0() + " at path " + getPath());
    }

    @Override // p10.i
    public void g() throws IOException {
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        if (iC0 != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + d0() + " at path " + getPath());
        }
        int i11 = this.f59265a;
        this.f59265a = i11 - 1;
        int[] iArr = this.f59268d;
        int i12 = i11 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f59280i = 0;
    }

    @Override // p10.i
    public void h0() throws IOException {
        if (s()) {
            this.f59283l = W0();
            this.f59280i = 11;
        }
    }

    @Override // p10.i
    public void k() throws IOException {
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        if (iC0 != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + d0() + " at path " + getPath());
        }
        int i11 = this.f59265a;
        int i12 = i11 - 1;
        this.f59265a = i12;
        this.f59267c[i12] = null;
        int[] iArr = this.f59268d;
        int i13 = i11 - 2;
        iArr[i13] = iArr[i13] + 1;
        this.f59280i = 0;
    }

    @Override // p10.i
    public int n0(i.a aVar) throws IOException {
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        if (iC0 < 12 || iC0 > 15) {
            return -1;
        }
        if (iC0 == 15) {
            return D0(this.f59283l, aVar);
        }
        int iL = this.f59278g.L(aVar.f59272b);
        if (iL != -1) {
            this.f59280i = 0;
            this.f59267c[this.f59265a - 1] = aVar.f59271a[iL];
            return iL;
        }
        String str = this.f59267c[this.f59265a - 1];
        String strW0 = W0();
        int iD0 = D0(strW0, aVar);
        if (iD0 == -1) {
            this.f59280i = 15;
            this.f59283l = strW0;
            this.f59267c[this.f59265a - 1] = str;
        }
        return iD0;
    }

    @Override // p10.i
    public int o0(i.a aVar) throws IOException {
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        if (iC0 < 8 || iC0 > 11) {
            return -1;
        }
        if (iC0 == 11) {
            return P0(this.f59283l, aVar);
        }
        int iL = this.f59278g.L(aVar.f59272b);
        if (iL != -1) {
            this.f59280i = 0;
            int[] iArr = this.f59268d;
            int i11 = this.f59265a - 1;
            iArr[i11] = iArr[i11] + 1;
            return iL;
        }
        String strA0 = a0();
        int iP0 = P0(strA0, aVar);
        if (iP0 == -1) {
            this.f59280i = 11;
            this.f59283l = strA0;
            this.f59268d[this.f59265a - 1] = r0[r1] - 1;
        }
        return iP0;
    }

    @Override // p10.i
    public void p0() throws IOException {
        if (this.f59270f) {
            i.b bVarD0 = d0();
            W0();
            throw new JsonDataException("Cannot skip unexpected " + bVarD0 + " at " + getPath());
        }
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        if (iC0 == 14) {
            W1();
        } else if (iC0 == 13) {
            T1(f59274n);
        } else if (iC0 == 12) {
            T1(f59273m);
        } else if (iC0 != 15) {
            throw new JsonDataException("Expected a name but was " + d0() + " at path " + getPath());
        }
        this.f59280i = 0;
        this.f59267c[this.f59265a - 1] = Address.ADDRESS_NULL_PLACEHOLDER;
    }

    @Override // p10.i
    public void r0() throws IOException {
        if (this.f59270f) {
            throw new JsonDataException("Cannot skip unexpected " + d0() + " at " + getPath());
        }
        int i11 = 0;
        do {
            int iC0 = this.f59280i;
            if (iC0 == 0) {
                iC0 = C0();
            }
            if (iC0 == 3) {
                i0(1);
            } else if (iC0 == 1) {
                i0(3);
            } else {
                if (iC0 == 4) {
                    i11--;
                    if (i11 < 0) {
                        throw new JsonDataException("Expected a value but was " + d0() + " at path " + getPath());
                    }
                    this.f59265a--;
                } else if (iC0 == 2) {
                    i11--;
                    if (i11 < 0) {
                        throw new JsonDataException("Expected a value but was " + d0() + " at path " + getPath());
                    }
                    this.f59265a--;
                } else if (iC0 == 14 || iC0 == 10) {
                    W1();
                } else if (iC0 == 9 || iC0 == 13) {
                    T1(f59274n);
                } else if (iC0 == 8 || iC0 == 12) {
                    T1(f59273m);
                } else if (iC0 == 17) {
                    this.f59279h.skip(this.f59282k);
                } else if (iC0 == 18) {
                    throw new JsonDataException("Expected a value but was " + d0() + " at path " + getPath());
                }
                this.f59280i = 0;
            }
            i11++;
            this.f59280i = 0;
        } while (i11 != 0);
        int[] iArr = this.f59268d;
        int i12 = this.f59265a;
        int i13 = i12 - 1;
        iArr[i13] = iArr[i13] + 1;
        this.f59267c[i12 - 1] = Address.ADDRESS_NULL_PLACEHOLDER;
    }

    @Override // p10.i
    public boolean s() throws IOException {
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        return (iC0 == 2 || iC0 == 4 || iC0 == 18) ? false : true;
    }

    public String toString() {
        return "JsonReader(" + this.f59278g + ")";
    }

    @Override // p10.i
    public boolean z() throws IOException {
        int iC0 = this.f59280i;
        if (iC0 == 0) {
            iC0 = C0();
        }
        if (iC0 == 5) {
            this.f59280i = 0;
            int[] iArr = this.f59268d;
            int i11 = this.f59265a - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (iC0 == 6) {
            this.f59280i = 0;
            int[] iArr2 = this.f59268d;
            int i12 = this.f59265a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + d0() + " at path " + getPath());
    }
}
