package um;

import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import java.io.EOFException;
import java.io.IOException;
import jf0.g;
import jf0.h;
import um.c;

/* JADX INFO: compiled from: JsonUtf8Reader.java */
/* JADX INFO: loaded from: classes3.dex */
final class e extends c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final h f76346n = h.d("'\\");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final h f76347o = h.d("\"\\");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final h f76348p = h.d("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final h f76349q = h.d("\n\r");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final h f76350r = h.d("*/");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g f76351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final jf0.e f76352i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f76353j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f76354k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f76355l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f76356m;

    e(g gVar) {
        if (gVar == null) {
            throw new NullPointerException("source == null");
        }
        this.f76351h = gVar;
        this.f76352i = gVar.getBufferField();
        d0(6);
    }

    private int A0(String str, c.a aVar) {
        int length = aVar.f76344a.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(aVar.f76344a[i11])) {
                this.f76353j = 0;
                this.f76340c[this.f76338a - 1] = str;
                return i11;
            }
        }
        return -1;
    }

    private boolean C0(int i11) throws IOException {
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
        r0();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        r6.f76352i.skip(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r2 != 47) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r6.f76351h.request(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        r0();
        r3 = r6.f76352i.E(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r3 == 42) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r3 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r6.f76352i.readByte();
        r6.f76352i.readByte();
        R1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r6.f76352i.readByte();
        r6.f76352i.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (d1() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        throw p0("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        if (r2 != 35) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        r0();
        R1();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int D0(boolean r7) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
        L1:
            r1 = r0
        L2:
            jf0.g r2 = r6.f76351h
            int r3 = r1 + 1
            long r4 = (long) r3
            boolean r2 = r2.request(r4)
            if (r2 == 0) goto L80
            jf0.e r2 = r6.f76352i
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
            jf0.e r3 = r6.f76352i
            long r4 = (long) r1
            r3.skip(r4)
            r1 = 47
            if (r2 != r1) goto L72
            jf0.g r3 = r6.f76351h
            r4 = 2
            boolean r3 = r3.request(r4)
            if (r3 != 0) goto L3a
            goto L7d
        L3a:
            r6.r0()
            jf0.e r3 = r6.f76352i
            r4 = 1
            byte r3 = r3.E(r4)
            r4 = 42
            if (r3 == r4) goto L5a
            if (r3 == r1) goto L4c
            goto L7d
        L4c:
            jf0.e r1 = r6.f76352i
            r1.readByte()
            jf0.e r1 = r6.f76352i
            r1.readByte()
            r6.R1()
            goto L1
        L5a:
            jf0.e r1 = r6.f76352i
            r1.readByte()
            jf0.e r1 = r6.f76352i
            r1.readByte()
            boolean r1 = r6.d1()
            if (r1 == 0) goto L6b
            goto L1
        L6b:
            java.lang.String r7 = "Unterminated comment"
            um.b r7 = r6.p0(r7)
            throw r7
        L72:
            r1 = 35
            if (r2 != r1) goto L7d
            r6.r0()
            r6.R1()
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
        throw new UnsupportedOperationException("Method not decompiled: um.e.D0(boolean):int");
    }

    private String P0(h hVar) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jU0 = this.f76351h.u0(hVar);
            if (jU0 == -1) {
                throw p0("Unterminated string");
            }
            if (this.f76352i.E(jU0) != 92) {
                if (sb2 == null) {
                    String strN0 = this.f76352i.N0(jU0);
                    this.f76352i.readByte();
                    return strN0;
                }
                sb2.append(this.f76352i.N0(jU0));
                this.f76352i.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.f76352i.N0(jU0));
            this.f76352i.readByte();
            sb2.append(b1());
        }
    }

    private void R1() throws IOException {
        long jU0 = this.f76351h.u0(f76349q);
        jf0.e eVar = this.f76352i;
        eVar.skip(jU0 != -1 ? jU0 + 1 : eVar.getSize());
    }

    private void S1() throws IOException {
        long jU0 = this.f76351h.u0(f76348p);
        jf0.e eVar = this.f76352i;
        if (jU0 == -1) {
            jU0 = eVar.getSize();
        }
        eVar.skip(jU0);
    }

    private String T0() throws IOException {
        long jU0 = this.f76351h.u0(f76348p);
        return jU0 != -1 ? this.f76352i.N0(jU0) : this.f76352i.c1();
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
    private int W0() throws IOException {
        String str;
        String str2;
        int i11;
        byte bE = this.f76352i.E(0L);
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
            if (!this.f76351h.request(i13)) {
                return 0;
            }
            byte bE2 = this.f76352i.E(i12);
            if (bE2 != str.charAt(i12) && bE2 != str2.charAt(i12)) {
                return 0;
            }
            i12 = i13;
        }
        if (this.f76351h.request(length + 1) && C0(this.f76352i.E(length))) {
            return 0;
        }
        this.f76352i.skip(length);
        this.f76353j = i11;
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0089, code lost:
    
        if (C0(r1) != false) goto L66;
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
    
        r19.f76354k = r8;
        r19.f76352i.skip(r5);
        r19.f76353j = 16;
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
    
        r19.f76355l = r5;
        r19.f76353j = 17;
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
    private int X0() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: um.e.X0():int");
    }

    private char b1() throws IOException {
        int i11;
        if (!this.f76351h.request(1L)) {
            throw p0("Unterminated escape sequence");
        }
        byte b11 = this.f76352i.readByte();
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
            if (this.f76342e) {
                return (char) b11;
            }
            throw p0("Invalid escape sequence: \\" + ((char) b11));
        }
        if (!this.f76351h.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            byte bE = this.f76352i.E(i12);
            char c12 = (char) (c11 << 4);
            if (bE >= 48 && bE <= 57) {
                i11 = bE - 48;
            } else if (bE >= 97 && bE <= 102) {
                i11 = bE - 87;
            } else {
                if (bE < 65 || bE > 70) {
                    throw p0("\\u" + this.f76352i.N0(4L));
                }
                i11 = bE - 55;
            }
            c11 = (char) (c12 + i11);
        }
        this.f76352i.skip(4L);
        return c11;
    }

    private void c1(h hVar) throws IOException {
        while (true) {
            long jU0 = this.f76351h.u0(hVar);
            if (jU0 == -1) {
                throw p0("Unterminated string");
            }
            if (this.f76352i.E(jU0) != 92) {
                this.f76352i.skip(jU0 + 1);
                return;
            } else {
                this.f76352i.skip(jU0 + 1);
                b1();
            }
        }
    }

    private boolean d1() throws IOException {
        g gVar = this.f76351h;
        h hVar = f76350r;
        long jW = gVar.W(hVar);
        boolean z11 = jW != -1;
        jf0.e eVar = this.f76352i;
        eVar.skip(z11 ? jW + ((long) hVar.F()) : eVar.getSize());
        return z11;
    }

    private void r0() throws IOException {
        if (!this.f76342e) {
            throw p0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private int v0() throws IOException {
        int[] iArr = this.f76339b;
        int i11 = this.f76338a;
        int i12 = iArr[i11 - 1];
        if (i12 == 1) {
            iArr[i11 - 1] = 2;
        } else if (i12 == 2) {
            int iD0 = D0(true);
            this.f76352i.readByte();
            if (iD0 != 44) {
                if (iD0 != 59) {
                    if (iD0 != 93) {
                        throw p0("Unterminated array");
                    }
                    this.f76353j = 4;
                    return 4;
                }
                r0();
            }
        } else {
            if (i12 == 3 || i12 == 5) {
                iArr[i11 - 1] = 4;
                if (i12 == 5) {
                    int iD02 = D0(true);
                    this.f76352i.readByte();
                    if (iD02 != 44) {
                        if (iD02 != 59) {
                            if (iD02 != 125) {
                                throw p0("Unterminated object");
                            }
                            this.f76353j = 2;
                            return 2;
                        }
                        r0();
                    }
                }
                int iD03 = D0(true);
                if (iD03 == 34) {
                    this.f76352i.readByte();
                    this.f76353j = 13;
                    return 13;
                }
                if (iD03 == 39) {
                    this.f76352i.readByte();
                    r0();
                    this.f76353j = 12;
                    return 12;
                }
                if (iD03 != 125) {
                    r0();
                    if (!C0((char) iD03)) {
                        throw p0("Expected name");
                    }
                    this.f76353j = 14;
                    return 14;
                }
                if (i12 == 5) {
                    throw p0("Expected name");
                }
                this.f76352i.readByte();
                this.f76353j = 2;
                return 2;
            }
            if (i12 == 4) {
                iArr[i11 - 1] = 5;
                int iD04 = D0(true);
                this.f76352i.readByte();
                if (iD04 != 58) {
                    if (iD04 != 61) {
                        throw p0("Expected ':'");
                    }
                    r0();
                    if (this.f76351h.request(1L) && this.f76352i.E(0L) == 62) {
                        this.f76352i.readByte();
                    }
                }
            } else if (i12 == 6) {
                iArr[i11 - 1] = 7;
            } else if (i12 == 7) {
                if (D0(false) == -1) {
                    this.f76353j = 18;
                    return 18;
                }
                r0();
            } else if (i12 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iD05 = D0(true);
        if (iD05 == 34) {
            this.f76352i.readByte();
            this.f76353j = 9;
            return 9;
        }
        if (iD05 == 39) {
            r0();
            this.f76352i.readByte();
            this.f76353j = 8;
            return 8;
        }
        if (iD05 != 44 && iD05 != 59) {
            if (iD05 == 91) {
                this.f76352i.readByte();
                this.f76353j = 3;
                return 3;
            }
            if (iD05 != 93) {
                if (iD05 == 123) {
                    this.f76352i.readByte();
                    this.f76353j = 1;
                    return 1;
                }
                int iW0 = W0();
                if (iW0 != 0) {
                    return iW0;
                }
                int iX0 = X0();
                if (iX0 != 0) {
                    return iX0;
                }
                if (!C0(this.f76352i.E(0L))) {
                    throw p0("Expected value");
                }
                r0();
                this.f76353j = 10;
                return 10;
            }
            if (i12 == 1) {
                this.f76352i.readByte();
                this.f76353j = 4;
                return 4;
            }
        }
        if (i12 != 1 && i12 != 2) {
            throw p0("Unexpected value");
        }
        r0();
        this.f76353j = 7;
        return 7;
    }

    @Override // um.c
    public double A() throws IOException {
        int iV0 = this.f76353j;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 16) {
            this.f76353j = 0;
            int[] iArr = this.f76341d;
            int i11 = this.f76338a - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f76354k;
        }
        if (iV0 == 17) {
            this.f76356m = this.f76352i.N0(this.f76355l);
        } else if (iV0 == 9) {
            this.f76356m = P0(f76347o);
        } else if (iV0 == 8) {
            this.f76356m = P0(f76346n);
        } else if (iV0 == 10) {
            this.f76356m = T0();
        } else if (iV0 != 11) {
            throw new a("Expected a double but was " + b0() + " at path " + getPath());
        }
        this.f76353j = 11;
        try {
            double d11 = Double.parseDouble(this.f76356m);
            if (this.f76342e || !(Double.isNaN(d11) || Double.isInfinite(d11))) {
                this.f76356m = null;
                this.f76353j = 0;
                int[] iArr2 = this.f76341d;
                int i12 = this.f76338a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return d11;
            }
            throw new b("JSON forbids NaN and infinities: " + d11 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new a("Expected a double but was " + this.f76356m + " at path " + getPath());
        }
    }

    @Override // um.c
    public int E() throws IOException {
        int iV0 = this.f76353j;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 16) {
            long j11 = this.f76354k;
            int i11 = (int) j11;
            if (j11 == i11) {
                this.f76353j = 0;
                int[] iArr = this.f76341d;
                int i12 = this.f76338a - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new a("Expected an int but was " + this.f76354k + " at path " + getPath());
        }
        if (iV0 == 17) {
            this.f76356m = this.f76352i.N0(this.f76355l);
        } else if (iV0 == 9 || iV0 == 8) {
            String strP0 = iV0 == 9 ? P0(f76347o) : P0(f76346n);
            this.f76356m = strP0;
            try {
                int i13 = Integer.parseInt(strP0);
                this.f76353j = 0;
                int[] iArr2 = this.f76341d;
                int i14 = this.f76338a - 1;
                iArr2[i14] = iArr2[i14] + 1;
                return i13;
            } catch (NumberFormatException unused) {
            }
        } else if (iV0 != 11) {
            throw new a("Expected an int but was " + b0() + " at path " + getPath());
        }
        this.f76353j = 11;
        try {
            double d11 = Double.parseDouble(this.f76356m);
            int i15 = (int) d11;
            if (i15 == d11) {
                this.f76356m = null;
                this.f76353j = 0;
                int[] iArr3 = this.f76341d;
                int i16 = this.f76338a - 1;
                iArr3[i16] = iArr3[i16] + 1;
                return i15;
            }
            throw new a("Expected an int but was " + this.f76356m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new a("Expected an int but was " + this.f76356m + " at path " + getPath());
        }
    }

    @Override // um.c
    public String I() throws IOException {
        String strP0;
        int iV0 = this.f76353j;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 14) {
            strP0 = T0();
        } else if (iV0 == 13) {
            strP0 = P0(f76347o);
        } else if (iV0 == 12) {
            strP0 = P0(f76346n);
        } else {
            if (iV0 != 15) {
                throw new a("Expected a name but was " + b0() + " at path " + getPath());
            }
            strP0 = this.f76356m;
        }
        this.f76353j = 0;
        this.f76340c[this.f76338a - 1] = strP0;
        return strP0;
    }

    @Override // um.c
    public String S() throws IOException {
        String strN0;
        int iV0 = this.f76353j;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 10) {
            strN0 = T0();
        } else if (iV0 == 9) {
            strN0 = P0(f76347o);
        } else if (iV0 == 8) {
            strN0 = P0(f76346n);
        } else if (iV0 == 11) {
            strN0 = this.f76356m;
            this.f76356m = null;
        } else if (iV0 == 16) {
            strN0 = Long.toString(this.f76354k);
        } else {
            if (iV0 != 17) {
                throw new a("Expected a string but was " + b0() + " at path " + getPath());
            }
            strN0 = this.f76352i.N0(this.f76355l);
        }
        this.f76353j = 0;
        int[] iArr = this.f76341d;
        int i11 = this.f76338a - 1;
        iArr[i11] = iArr[i11] + 1;
        return strN0;
    }

    @Override // um.c
    public c.b b0() throws IOException {
        int iV0 = this.f76353j;
        if (iV0 == 0) {
            iV0 = v0();
        }
        switch (iV0) {
            case 1:
                return c.b.BEGIN_OBJECT;
            case 2:
                return c.b.END_OBJECT;
            case 3:
                return c.b.BEGIN_ARRAY;
            case 4:
                return c.b.END_ARRAY;
            case 5:
            case 6:
                return c.b.BOOLEAN;
            case 7:
                return c.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return c.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return c.b.NAME;
            case 16:
            case 17:
                return c.b.NUMBER;
            case 18:
                return c.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f76353j = 0;
        this.f76339b[0] = 8;
        this.f76338a = 1;
        this.f76352i.e();
        this.f76351h.close();
    }

    @Override // um.c
    public void f() throws IOException {
        int iV0 = this.f76353j;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 3) {
            d0(1);
            this.f76341d[this.f76338a - 1] = 0;
            this.f76353j = 0;
        } else {
            throw new a("Expected BEGIN_ARRAY but was " + b0() + " at path " + getPath());
        }
    }

    @Override // um.c
    public void g() throws IOException {
        int iV0 = this.f76353j;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 1) {
            d0(3);
            this.f76353j = 0;
            return;
        }
        throw new a("Expected BEGIN_OBJECT but was " + b0() + " at path " + getPath());
    }

    @Override // um.c
    public int h0(c.a aVar) throws IOException {
        int iV0 = this.f76353j;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 < 12 || iV0 > 15) {
            return -1;
        }
        if (iV0 == 15) {
            return A0(this.f76356m, aVar);
        }
        int iL = this.f76351h.L(aVar.f76345b);
        if (iL != -1) {
            this.f76353j = 0;
            this.f76340c[this.f76338a - 1] = aVar.f76344a[iL];
            return iL;
        }
        String str = this.f76340c[this.f76338a - 1];
        String strI = I();
        int iA0 = A0(strI, aVar);
        if (iA0 == -1) {
            this.f76353j = 15;
            this.f76356m = strI;
            this.f76340c[this.f76338a - 1] = str;
        }
        return iA0;
    }

    @Override // um.c
    public void i0() throws IOException {
        if (this.f76343f) {
            throw new a("Cannot skip unexpected " + b0() + " at " + getPath());
        }
        int iV0 = this.f76353j;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 14) {
            S1();
        } else if (iV0 == 13) {
            c1(f76347o);
        } else if (iV0 == 12) {
            c1(f76346n);
        } else if (iV0 != 15) {
            throw new a("Expected a name but was " + b0() + " at path " + getPath());
        }
        this.f76353j = 0;
        this.f76340c[this.f76338a - 1] = Address.ADDRESS_NULL_PLACEHOLDER;
    }

    @Override // um.c
    public void k() throws IOException {
        int iV0 = this.f76353j;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 != 4) {
            throw new a("Expected END_ARRAY but was " + b0() + " at path " + getPath());
        }
        int i11 = this.f76338a;
        this.f76338a = i11 - 1;
        int[] iArr = this.f76341d;
        int i12 = i11 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f76353j = 0;
    }

    @Override // um.c
    public void n0() throws IOException {
        if (this.f76343f) {
            throw new a("Cannot skip unexpected " + b0() + " at " + getPath());
        }
        int i11 = 0;
        do {
            int iV0 = this.f76353j;
            if (iV0 == 0) {
                iV0 = v0();
            }
            if (iV0 == 3) {
                d0(1);
            } else if (iV0 == 1) {
                d0(3);
            } else {
                if (iV0 == 4) {
                    i11--;
                    if (i11 < 0) {
                        throw new a("Expected a value but was " + b0() + " at path " + getPath());
                    }
                    this.f76338a--;
                } else if (iV0 == 2) {
                    i11--;
                    if (i11 < 0) {
                        throw new a("Expected a value but was " + b0() + " at path " + getPath());
                    }
                    this.f76338a--;
                } else if (iV0 == 14 || iV0 == 10) {
                    S1();
                } else if (iV0 == 9 || iV0 == 13) {
                    c1(f76347o);
                } else if (iV0 == 8 || iV0 == 12) {
                    c1(f76346n);
                } else if (iV0 == 17) {
                    this.f76352i.skip(this.f76355l);
                } else if (iV0 == 18) {
                    throw new a("Expected a value but was " + b0() + " at path " + getPath());
                }
                this.f76353j = 0;
            }
            i11++;
            this.f76353j = 0;
        } while (i11 != 0);
        int[] iArr = this.f76341d;
        int i12 = this.f76338a;
        int i13 = i12 - 1;
        iArr[i13] = iArr[i13] + 1;
        this.f76340c[i12 - 1] = Address.ADDRESS_NULL_PLACEHOLDER;
    }

    @Override // um.c
    public void s() throws IOException {
        int iV0 = this.f76353j;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 != 2) {
            throw new a("Expected END_OBJECT but was " + b0() + " at path " + getPath());
        }
        int i11 = this.f76338a;
        int i12 = i11 - 1;
        this.f76338a = i12;
        this.f76340c[i12] = null;
        int[] iArr = this.f76341d;
        int i13 = i11 - 2;
        iArr[i13] = iArr[i13] + 1;
        this.f76353j = 0;
    }

    public String toString() {
        return "JsonReader(" + this.f76351h + ")";
    }

    @Override // um.c
    public boolean u() throws IOException {
        int iV0 = this.f76353j;
        if (iV0 == 0) {
            iV0 = v0();
        }
        return (iV0 == 2 || iV0 == 4 || iV0 == 18) ? false : true;
    }

    @Override // um.c
    public boolean z() throws IOException {
        int iV0 = this.f76353j;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 5) {
            this.f76353j = 0;
            int[] iArr = this.f76341d;
            int i11 = this.f76338a - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (iV0 == 6) {
            this.f76353j = 0;
            int[] iArr2 = this.f76341d;
            int i12 = this.f76338a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        }
        throw new a("Expected a boolean but was " + b0() + " at path " + getPath());
    }
}
