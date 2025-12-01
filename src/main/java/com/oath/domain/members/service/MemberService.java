package com.oath.domain.members.service;

import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.oath.common.exception.Exception401;
import com.oath.common.exception.Exception404;
import com.oath.common.exception.Exception409;
import com.oath.domain.members.domain.Member;
import com.oath.domain.members.domain.Role;
import com.oath.domain.members.domain.SocialType;
import com.oath.domain.members.domain.Status;
import com.oath.domain.members.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class MemberService {
    private final MemberRepository memberRepository;

    /**
     * 회원가입
     */
    public Member signup(String username, String email, String password) {
        // 이메일 중복 체크
        if (memberRepository.findByEmail(email).isPresent()) {
            throw new Exception409("이미 사용 중인 이메일입니다.");
        }

        Member member = Member.builder().username(username).email(email).password(password) // SSR에서는
                                                                                            // 단순
                                                                                            // 비밀번호
                                                                                            // 저장
                                                                                            // (암호화
                                                                                            // 생략)
                .role(Role.USER).status(Status.ACTIVE).socialType(SocialType.LOCAL)
                .createdAt(LocalDateTime.now()).lastLogin(LocalDateTime.now()).build();

        return memberRepository.save(member);
    }

    /**
     * 로그인
     */
    @Transactional(readOnly = true)
    public Member login(String email, String password) {
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new Exception401("이메일 또는 비밀번호가 일치하지 않습니다."));

        // 비밀번호 확인 (단순 비교)
        if (!password.equals(member.getPassword())) {
            throw new Exception401("이메일 또는 비밀번호가 일치하지 않습니다.");
        }

        // 계정 상태 확인
        if (member.getStatus() != Status.ACTIVE) {
            throw new Exception401("사용이 중지된 계정입니다.");
        }

        // 마지막 로그인 시간 업데이트
        member.setLastLogin(LocalDateTime.now());

        return member;
    }

    /**
     * 회원 조회
     */
    @Transactional(readOnly = true)
    public Member getMember(Long memberId) {
        return memberRepository.findById(memberId)
                .orElseThrow(() -> new Exception404("회원을 찾을 수 없습니다."));
    }
}
