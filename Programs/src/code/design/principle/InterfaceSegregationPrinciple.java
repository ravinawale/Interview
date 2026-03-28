package code.design.principle;

import java.util.List;

public class InterfaceSegregationPrinciple {
  // Clients should not be forced to depend on methods they do not use.
  // Prefer many small, specific interfaces over one large, general-purpose interface.
}

interface UserService {
    void login();
    void register();
    void generateReport();
    void exportData();
}

interface AuthService {
    void login();
    void register();
}

interface ReportService {
    void generateReport();
}

interface ExportService {
    void exportData();
}
