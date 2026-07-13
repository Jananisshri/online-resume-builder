import React from 'react';
import { render, screen, fireEvent, waitFor } from '@testing-library/react';
import App from '../App';
import axios from 'axios';
import "@testing-library/jest-dom"

jest.mock('axios');

// Mock alert
beforeAll(() => {
  jest.spyOn(window, 'alert').mockImplementation(() => {});
});

// Test 1: ReactAppHeadingRender
test('React_BuildUIComponents_ReactAppHeadingRender', () => {
  render(<App />);
  const heading = screen.getByText(/Online Resume Builder/i);
  expect(heading).toBeInTheDocument();
});

// Test 2: ResumeFormFullNameFieldExists
test('React_BuildUIComponents_ResumeFormFullNameFieldExists', () => {
  render(<App />);
  const input = screen.getByPlaceholderText(/Full Name/i);
  expect(input).toBeInTheDocument();
});

// Test 3: UpdateFullNameState
test('React_BuildUIComponents_UpdateFullNameState', () => {
  render(<App />);
  const input = screen.getByPlaceholderText(/Full Name/i);
  fireEvent.change(input, { target: { value: 'John Doe' } });
  expect(input.value).toBe('John Doe');
});

// Test 4: HandleSkillsListInput
test('React_BuildUIComponents_HandleSkillsListInput', () => {
  render(<App />);
  const textarea = screen.getByPlaceholderText(/Skills/i);
  fireEvent.change(textarea, { target: { value: 'Java\nReact' } });
  expect(textarea.value).toBe('Java\nReact');
});

// Test 5: ResumePreviewReflectsForm
test('React_BuildUIComponents_ResumePreviewReflectsForm', () => {
  render(<App />);
  fireEvent.change(screen.getByPlaceholderText(/Full Name/i), {
    target: { value: 'Jane Smith' }
  });
  const preview = screen.getByText(/Jane Smith/i);
  expect(preview).toBeInTheDocument();
});

// Test 6: SaveResumeCallsAxios
test('React_APIIntegration_TestingAndAPIDocumentation_SaveResumeCallsAxios', async () => {
  axios.post.mockResolvedValue({ data: { id: 123 } });

  render(<App />);
  fireEvent.change(screen.getByPlaceholderText(/Full Name/i), {
    target: { value: 'Test User' }
  });
  fireEvent.click(screen.getByText(/Save Resume/i));

  await waitFor(() =>
    expect(window.alert).toHaveBeenCalledWith('Resume saved successfully!')
  );
});

// Test 8: DownloadResumeWithoutSave
test('React_UITestingAndResponsivenessFixes_DownloadResumeWithoutSave', () => {
  render(<App />);
  fireEvent.click(screen.getByText(/Download PDF/i));
  expect(window.alert).toHaveBeenCalledWith('Please save the resume before downloading.');
});

// Test 9: FormMultipleFieldsUpdate
test('React_BuildUIComponents_FormMultipleFieldsUpdate', () => {
  render(<App />);
  fireEvent.change(screen.getByPlaceholderText(/Email/i), {
    target: { value: 'user@example.com' }
  });
  fireEvent.change(screen.getByPlaceholderText(/Phone/i), {
    target: { value: '9876543210' }
  });
  expect(screen.getByPlaceholderText(/Email/i).value).toBe('user@example.com');
  expect(screen.getByPlaceholderText(/Phone/i).value).toBe('9876543210');
});

// Test 10: ResumePreviewListsRender
test('React_UITestingAndResponsivenessFixes_ResumePreviewListsRender', () => {
  render(<App />);
  fireEvent.change(screen.getByPlaceholderText(/Skills/i), {
    target: { value: 'Java\nSpring\nReact' }
  });
  const listItems = screen.getAllByRole('listitem');
  expect(listItems.length).toBeGreaterThanOrEqual(3);
});


