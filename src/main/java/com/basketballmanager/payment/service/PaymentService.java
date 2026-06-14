package com.basketballmanager.payment.service;

import com.basketballmanager.payment.domain.Payment;
import com.basketballmanager.payment.domain.PaymentStatus;
import com.basketballmanager.payment.dto.OutstandingFeesResponse;
import com.basketballmanager.payment.dto.PaymentRequest;
import com.basketballmanager.payment.dto.PaymentResponse;
import com.basketballmanager.payment.repository.PaymentRepository;
import com.basketballmanager.shared.exception.ResourceNotFoundException;
import com.basketballmanager.student.repository.StudentRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Payment application service.
 */
@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final StudentRepository studentRepository;

    public PaymentService(PaymentRepository paymentRepository, StudentRepository studentRepository) {
        this.paymentRepository = paymentRepository;
        this.studentRepository = studentRepository;
    }

    @Transactional
    public PaymentResponse create(PaymentRequest request) {
        var student = studentRepository.findById(request.studentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student", request.studentId()));
        Payment payment = new Payment();
        payment.setStudent(student);
        payment.setAmount(request.amount());
        payment.setPaymentDate(request.paymentDate());
        payment.setStatus(request.status());
        return toResponse(paymentRepository.save(payment));
    }

    @Transactional(readOnly = true)
    public Page<PaymentResponse> list(Pageable pageable) {
        return paymentRepository.findAllByOrderByPaymentDateDesc(pageable).map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public List<PaymentResponse> studentHistory(Long studentId) {
        return paymentRepository.findByStudentIdOrderByPaymentDateDesc(studentId).stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public OutstandingFeesResponse outstanding() {
        return new OutstandingFeesResponse(
                paymentRepository.sumByStatus(PaymentStatus.PENDING),
                paymentRepository.sumByStatus(PaymentStatus.OVERDUE)
        );
    }

    private PaymentResponse toResponse(Payment payment) {
        return new PaymentResponse(
                payment.getId(),
                payment.getStudent().getId(),
                payment.getStudent().getFullName(),
                payment.getAmount(),
                payment.getPaymentDate(),
                payment.getStatus()
        );
    }
}
