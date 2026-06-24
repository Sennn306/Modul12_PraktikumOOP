package pdf;

import domain.KRS;

public interface KRSReport {
    void generate(KRS krs, int ukt);
}