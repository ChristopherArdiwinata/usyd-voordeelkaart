package x6;

/* JADX INFO: compiled from: GuidelineReference.java */
/* JADX INFO: loaded from: classes.dex */
class j extends p {
    j(w6.e eVar) {
        super(eVar);
        eVar.f83083e.f();
        eVar.f83085f.f();
        this.f86106f = ((w6.h) eVar).z1();
    }

    private void q(f fVar) {
        this.f86108h.f86068k.add(fVar);
        fVar.f86069l.add(this.f86108h);
    }

    @Override // x6.p, x6.d
    public void a(d dVar) {
        f fVar = this.f86108h;
        if (fVar.f86060c && !fVar.f86067j) {
            this.f86108h.d((int) ((fVar.f86069l.get(0).f86064g * ((w6.h) this.f86102b).C1()) + 0.5f));
        }
    }

    @Override // x6.p
    void d() {
        w6.h hVar = (w6.h) this.f86102b;
        int iA1 = hVar.A1();
        int iB1 = hVar.B1();
        hVar.C1();
        if (hVar.z1() == 1) {
            if (iA1 != -1) {
                this.f86108h.f86069l.add(this.f86102b.f83080c0.f83083e.f86108h);
                this.f86102b.f83080c0.f83083e.f86108h.f86068k.add(this.f86108h);
                this.f86108h.f86063f = iA1;
            } else if (iB1 != -1) {
                this.f86108h.f86069l.add(this.f86102b.f83080c0.f83083e.f86109i);
                this.f86102b.f83080c0.f83083e.f86109i.f86068k.add(this.f86108h);
                this.f86108h.f86063f = -iB1;
            } else {
                f fVar = this.f86108h;
                fVar.f86059b = true;
                fVar.f86069l.add(this.f86102b.f83080c0.f83083e.f86109i);
                this.f86102b.f83080c0.f83083e.f86109i.f86068k.add(this.f86108h);
            }
            q(this.f86102b.f83083e.f86108h);
            q(this.f86102b.f83083e.f86109i);
            return;
        }
        if (iA1 != -1) {
            this.f86108h.f86069l.add(this.f86102b.f83080c0.f83085f.f86108h);
            this.f86102b.f83080c0.f83085f.f86108h.f86068k.add(this.f86108h);
            this.f86108h.f86063f = iA1;
        } else if (iB1 != -1) {
            this.f86108h.f86069l.add(this.f86102b.f83080c0.f83085f.f86109i);
            this.f86102b.f83080c0.f83085f.f86109i.f86068k.add(this.f86108h);
            this.f86108h.f86063f = -iB1;
        } else {
            f fVar2 = this.f86108h;
            fVar2.f86059b = true;
            fVar2.f86069l.add(this.f86102b.f83080c0.f83085f.f86109i);
            this.f86102b.f83080c0.f83085f.f86109i.f86068k.add(this.f86108h);
        }
        q(this.f86102b.f83085f.f86108h);
        q(this.f86102b.f83085f.f86109i);
    }

    @Override // x6.p
    public void e() {
        if (((w6.h) this.f86102b).z1() == 1) {
            this.f86102b.t1(this.f86108h.f86064g);
        } else {
            this.f86102b.u1(this.f86108h.f86064g);
        }
    }

    @Override // x6.p
    void f() {
        this.f86108h.c();
    }

    @Override // x6.p
    boolean m() {
        return false;
    }
}
